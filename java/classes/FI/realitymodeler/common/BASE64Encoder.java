
package FI.realitymodeler.common;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;

/**
 */
public class BASE64Encoder extends Encoder {

    private final static char characterArray[] = {
        //		 0   1   2   3   4   5   6   7
        'A','B','C','D','E','F','G','H', // 0
        'I','J','K','L','M','N','O','P', // 1
        'Q','R','S','T','U','V','W','X', // 2
        'Y','Z','a','b','c','d','e','f', // 3
        'g','h','i','j','k','l','m','n', // 4
        'o','p','q','r','s','t','u','v', // 5
        'w','x','y','z','0','1','2','3', // 6
        '4','5','6','7','8','9','+','/'  // 7
    };

    private int bytesInSequence = 57;

    public BASE64Encoder() {
    }

    public BASE64Encoder(int bytesInSequence) {
        if (bytesInSequence <= 0) {
            noSequenceSuffix = true;
            return;
        }
        this.bytesInSequence = bytesInSequence;
    }

    /** 
     */
    protected void encodeToken(OutputStream out, byte data[], int offset, int len)
        throws IOException {
        byte a, b, c;
        if (len == 1) {
            a = data[offset];
            b = 0;
            c = 0;
            out.write(characterArray[(a >>> 2) & 0x3F]);
            out.write(characterArray[((a << 4) & 0x30) + ((b >>> 4) & 0xf)]);
            out.write('=');
            out.write('=');
        } else if (len == 2) {
            a = data[offset];
            b = data[offset+1];
            c = 0;
            out.write(characterArray[(a >>> 2) & 0x3F]);
            out.write(characterArray[((a << 4) & 0x30) + ((b >>> 4) & 0xf)]);
            out.write(characterArray[((b << 2) & 0x3c) + ((c >>> 6) & 0x3)]);
            out.write('=');
        } else {
            a = data[offset];
            b = data[offset+1];
            c = data[offset+2];
            out.write(characterArray[(a >>> 2) & 0x3F]);
            out.write(characterArray[((a << 4) & 0x30) + ((b >>> 4) & 0xf)]);
            out.write(characterArray[((b << 2) & 0x3c) + ((c >>> 6) & 0x3)]);
            out.write(characterArray[c & 0x3F]);
        }
    }

    protected int bytesInToken() {
        return 3;
    }

    protected int bytesInSequence() {
        return bytesInSequence;
    }

}
