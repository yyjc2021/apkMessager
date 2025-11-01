package p000X;

import com.facebook.acra.util.InputStreamField;
import java.io.BufferedReader;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23400v1 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public String A00(String str) throws IOException {
        int iIndexOf;
        if (!this.A05) {
            return str;
        }
        String str2 = this.A03;
        Pattern patternCompile = str2.isEmpty() ? null : Pattern.compile(str2);
        BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            String str3 = this.A01;
            if (!str3.isEmpty() && (iIndexOf = line.indexOf(61)) != -1 && str3.contains(AnonymousClass001.A0d(line, iIndexOf))) {
                line = "";
            }
            if (patternCompile != null) {
                Matcher matcher = patternCompile.matcher(line);
                while (matcher.find()) {
                    for (int i = 1; i <= matcher.groupCount(); i++) {
                        if (matcher.group(i) != null) {
                            line = line.replace(matcher.group(i), this.A04);
                        }
                    }
                }
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.append('\n');
            }
            stringBuffer.append(line);
        }
        if (str.endsWith("\n")) {
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public Map A01(Map map) {
        Object key;
        Object inputStreamField;
        if (!this.A05) {
            return map;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (!this.A00.contains((CharSequence) entryA13.getKey())) {
                if (!(this.A01.isEmpty() && this.A03.isEmpty()) && this.A02.contains((CharSequence) entryA13.getKey())) {
                    InputStreamField inputStreamField2 = (InputStreamField) entryA13.getValue();
                    key = entryA13.getKey();
                    final InputStream inputStream = inputStreamField2.mInputStream;
                    inputStreamField = new InputStreamField(new FilterInputStream(this, inputStream) { // from class: X.0v0
                        public int A00;
                        public String A01;
                        public final C23400v1 A02;

                        @Override // java.io.FilterInputStream, java.io.InputStream
                        public int read(byte[] bArr, int i, int i2) throws IOException {
                            if (bArr == null) {
                                throw new NullPointerException();
                            }
                            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                                throw new IndexOutOfBoundsException();
                            }
                            if (i2 == 0) {
                                return 0;
                            }
                            int i3 = read();
                            if (i3 == -1) {
                                return -1;
                            }
                            bArr[i] = (byte) i3;
                            int i4 = 1;
                            while (i4 < i2) {
                                int i5 = read();
                                if (i5 == -1) {
                                    break;
                                }
                                bArr[i + i4] = (byte) i5;
                                i4++;
                            }
                            return i4;
                        }

                        {
                            this.A02 = this;
                        }

                        @Override // java.io.FilterInputStream, java.io.InputStream
                        public int read(byte[] bArr) {
                            return read(bArr, 0, bArr.length);
                        }

                        @Override // java.io.FilterInputStream, java.io.InputStream
                        public int read() throws IOException {
                            String strA00 = this.A01;
                            if (strA00 == null || this.A00 >= strA00.length()) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                int i = 0;
                                while (i != -1 && sbA0k.length() < 5000 && (i = super.read()) != -1) {
                                    sbA0k.append((char) i);
                                    if (i == 10) {
                                        break;
                                    }
                                }
                                String string = sbA0k.toString();
                                this.A01 = string;
                                if (string.length() == 0) {
                                    strA00 = null;
                                } else {
                                    this.A00 = 0;
                                    strA00 = this.A02.A00(string);
                                }
                                this.A01 = strA00;
                            }
                            if (strA00 == null) {
                                return -1;
                            }
                            int i2 = this.A00;
                            this.A00 = i2 + 1;
                            return strA00.charAt(i2);
                        }
                    }, inputStreamField2.mSendCompressed, inputStreamField2.mSendAsAFile, inputStreamField2.mLength);
                } else {
                    key = entryA13.getKey();
                    inputStreamField = entryA13.getValue();
                }
                mapA0w.put(key, inputStreamField);
            }
        }
        return mapA0w;
    }
}
