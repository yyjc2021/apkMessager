package p000X;

import java.nio.charset.Charset;

/* renamed from: X.40q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C864440q extends AbstractC90994Mq {
    public final Charset A00;
    public final byte[] A01;

    public C864440q(String str, Charset charset) {
        super("text/plain");
        if (str == null) {
            throw AnonymousClass001.A0L("Text may not be null");
        }
        charset = charset == null ? Charset.forName("US-ASCII") : charset;
        this.A01 = str.getBytes(charset.name());
        this.A00 = charset;
    }
}
