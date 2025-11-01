package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.regex.Matcher;

/* renamed from: X.4Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC91024Mt implements InterfaceC93714a9 {
    public static final ThreadLocal A03 = new ThreadLocal() { // from class: X.40c
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new byte[EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH];
        }
    };
    public static final ThreadLocal A04 = new ThreadLocal() { // from class: X.40d
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new char[1024];
        }
    };
    public final C40F A00;
    public final Object A01;
    public volatile C42L A02;

    public AbstractC91024Mt(C40F c40f, Object obj) {
        this.A00 = c40f;
        this.A01 = obj;
    }

    public C42L A00() {
        C863040b c863040b = (C863040b) this;
        return c863040b.A01.A02(c863040b.A02);
    }

    public void A01() {
        File file = ((C863040b) this).A02;
        if (file.delete()) {
            return;
        }
        C18960nH.A0O("FileBatchPayloadIterator", "Failed to remove %s", file);
    }

    public void A02() {
    }

    public final void A03() {
        this.A02 = A00();
        C42L c42l = this.A02;
        synchronized (c42l) {
            if (c42l.A09()) {
                C18960nH.A0O("BatchLockState", "Attempting to lock a deleted entry: %s (owned by %s)", c42l.A02, c42l.A01);
            }
            if (c42l.A01 == this) {
                throw AnonymousClass001.A0P("Trying to re-enter the lock");
            }
            while (c42l.A01 != null) {
                try {
                    c42l.wait();
                } catch (InterruptedException unused) {
                }
            }
            c42l.A01();
            c42l.A01 = this;
        }
    }

    public void A04(Writer writer) throws IOException {
        C863040b c863040b = (C863040b) this;
        final FileInputStream fileInputStream = new FileInputStream(c863040b.A02);
        final ByteBuffer byteBufferWrap = ByteBuffer.wrap((byte[]) A03.get());
        Reader reader = new Reader(fileInputStream, byteBufferWrap) { // from class: X.42S
            public InputStream A00;
            public CharsetDecoder A01;
            public boolean A02;
            public final ByteBuffer A03;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fileInputStream);
                Charset charsetDefaultCharset = Charset.defaultCharset();
                this.A02 = false;
                this.A03 = byteBufferWrap;
                this.A00 = fileInputStream;
                CharsetDecoder charsetDecoderNewDecoder = charsetDefaultCharset.newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
                this.A01 = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
                byteBufferWrap.limit(0);
            }

            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (((Reader) this).lock) {
                    CharsetDecoder charsetDecoder = this.A01;
                    if (charsetDecoder != null) {
                        charsetDecoder.reset();
                    }
                    this.A01 = null;
                    InputStream inputStream = this.A00;
                    if (inputStream != null) {
                        inputStream.close();
                        this.A00 = null;
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0088 A[Catch: all -> 0x00d6, TryCatch #2 {, blocks: (B:4:0x0003, B:5:0x0005, B:9:0x000b, B:11:0x0012, B:13:0x0014, B:14:0x0023, B:17:0x002c, B:19:0x0032, B:24:0x0045, B:26:0x0061, B:33:0x0074, B:34:0x007c, B:36:0x0088, B:38:0x0092, B:23:0x003a, B:27:0x0063, B:29:0x0067, B:31:0x006b, B:41:0x00a3, B:42:0x00a9, B:43:0x00ae, B:45:0x00b4, B:48:0x00bd, B:50:0x00c4, B:51:0x00c9, B:47:0x00ba, B:57:0x00d5, B:6:0x0006, B:8:0x000a, B:53:0x00cb, B:54:0x00d2), top: B:64:0x0003, inners: #0, #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0063 A[EDGE_INSN: B:66:0x0063->B:27:0x0063 BREAK  A[LOOP:0: B:14:0x0023->B:39:0x009f], SYNTHETIC] */
            @Override // java.io.Reader
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public int read(char[] cArr, int i, int i2) {
                InputStream inputStream;
                synchronized (((Reader) this).lock) {
                    synchronized (((Reader) this).lock) {
                        inputStream = this.A00;
                        if (inputStream == null) {
                            throw new IOException("InputStreamReader is closed");
                        }
                    }
                    C42N.A01(cArr.length, i, i2);
                    if (i2 == 0) {
                        return 0;
                    }
                    CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i, i2);
                    CoderResult coderResultDecode = CoderResult.UNDERFLOW;
                    ByteBuffer byteBuffer = this.A03;
                    boolean z = !byteBuffer.hasRemaining();
                    while (true) {
                        if (!charBufferWrap.hasRemaining()) {
                            break;
                        }
                        if (z) {
                            try {
                            } catch (IOException e) {
                                AbstractC19000nL.A04("PoolFriendlyInputStreamReader", "Failed to check input stream availability", e);
                            }
                            if (inputStream.available() == 0 && charBufferWrap.position() > i) {
                                break;
                            }
                            int i3 = inputStream.read(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.limit(), byteBuffer.capacity() - byteBuffer.limit());
                            if (i3 != -1) {
                                if (i3 == 0) {
                                    break;
                                }
                                byteBuffer.limit(byteBuffer.limit() + i3);
                                coderResultDecode = this.A01.decode(byteBuffer, charBufferWrap, false);
                                if (coderResultDecode.isUnderflow()) {
                                    break;
                                }
                                if (byteBuffer.limit() == byteBuffer.capacity()) {
                                    byteBuffer.compact();
                                    byteBuffer.limit(byteBuffer.position());
                                    byteBuffer.position(0);
                                }
                                z = true;
                            } else {
                                this.A02 = true;
                                break;
                            }
                        } else {
                            coderResultDecode = this.A01.decode(byteBuffer, charBufferWrap, false);
                            if (coderResultDecode.isUnderflow()) {
                            }
                        }
                    }
                    CoderResult coderResult = CoderResult.UNDERFLOW;
                    if (coderResultDecode == coderResult && this.A02) {
                        coderResultDecode = this.A01.decode(byteBuffer, charBufferWrap, true);
                        if (coderResultDecode == coderResult) {
                            coderResultDecode = this.A01.flush(charBufferWrap);
                        }
                        this.A01.reset();
                    }
                    if (coderResultDecode.isMalformed() || coderResultDecode.isUnmappable()) {
                        coderResultDecode.throwException();
                    }
                    return charBufferWrap.position() - i != 0 ? charBufferWrap.position() - i : -1;
                }
            }

            @Override // java.io.Reader
            public boolean ready() {
                InputStream inputStream;
                boolean z;
                synchronized (((Reader) this).lock) {
                    synchronized (((Reader) this).lock) {
                        inputStream = this.A00;
                        if (inputStream == null) {
                            throw new IOException("InputStreamReader is closed");
                        }
                    }
                    z = true;
                    try {
                        if (!this.A03.hasRemaining()) {
                            if (inputStream.available() <= 0) {
                                z = false;
                            }
                        }
                    } catch (IOException e) {
                        AbstractC19000nL.A04("PoolFriendlyInputStreamReader", "Failed to check input stream availability in ready()", e);
                        return false;
                    }
                }
                return z;
            }

            @Override // java.io.Reader
            public int read() {
                char c;
                synchronized (((Reader) this).lock) {
                    if (this.A00 != null) {
                        char[] cArr = new char[1];
                        c = '\uffff';
                        if (read(cArr, 0, 1) != -1) {
                            c = cArr[0];
                        }
                    } else {
                        throw new IOException("InputStreamReader is closed");
                    }
                }
                return c;
            }
        };
        try {
            char[] cArr = (char[]) A04.get();
            boolean z = false;
            while (true) {
                int i = reader.read(cArr);
                if (i == -1) {
                    return;
                }
                if (z) {
                    writer.write(cArr, 0, i);
                } else {
                    C44P c44p = c863040b.A00;
                    c44p.init();
                    Matcher matcher = c863040b.A04.matcher(CharBuffer.wrap(cArr));
                    int iEnd = 0;
                    while (matcher.find()) {
                        int iStart = matcher.start();
                        iEnd = matcher.end();
                        writer.write(cArr, 0, iStart);
                        String claim = c44p.getClaim();
                        if (claim != null) {
                            writer.write(claim);
                        }
                    }
                    writer.write(cArr, iEnd, i - iEnd);
                    z = true;
                }
            }
        } finally {
            reader.close();
        }
    }

    @Override // p000X.InterfaceC93714a9
    public final boolean BRZ() {
        boolean z;
        C42L c42l = this.A02;
        if (c42l == null) {
            return false;
        }
        synchronized (c42l) {
            z = c42l.A01 == this;
        }
        return z;
    }

    @Override // p000X.C4ZX
    public boolean BZN() {
        return false;
    }

    @Override // p000X.C4ZX
    public final void BiU() {
        if (this.A02 == null) {
            throw AnonymousClass001.A0P("mBatchLock is null, and it should be locked");
        }
        this.A02.A07(this);
        A01();
        C42L c42l = this.A02;
        c42l.A07(this);
        c42l.A02();
    }

    @Override // p000X.C4ZX
    public final void DMV(Writer writer) throws IOException {
        if (!BRZ()) {
            A03();
        }
        A04(writer);
        C40F c40f = this.A00;
        writer.write(93);
        writer.write(44);
        C06T c06tA02 = c40f.A02.A02();
        try {
            c40f.A01.A00(c06tA02);
            C40H c40h = c40f.A00;
            if (c40h != null) {
                c40h.A00(c06tA02);
            }
            C06U.A00().A04(c06tA02, writer);
            c06tA02.A02();
            writer.write(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
            writer.flush();
        } catch (Throwable th) {
            c06tA02.A02();
            throw th;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append("{lockKey=");
        sbA0k.append(this.A01);
        sbA0k.append(";hasLock=");
        sbA0k.append(BRZ());
        return AnonymousClass001.A0e("}", sbA0k);
    }

    @Override // p000X.InterfaceC93714a9
    public final void unlock() {
        if (this.A02 == null) {
            throw AnonymousClass001.A0P("mBatchLock is null, and it should be locked");
        }
        this.A02.A07(this);
        this.A02.A06(this);
        A02();
        this.A02.A05();
        this.A02 = null;
    }
}
