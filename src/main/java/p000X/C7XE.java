package p000X;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* renamed from: X.7XE, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7XE {
    public static final byte[] A00;
    public static final byte[] A01;
    public static final byte[] A02;
    public static final byte[] A03;
    public static final byte[] A04;

    static {
        Charset charset = StandardCharsets.UTF_8;
        C24750yX.A0D(charset);
        A03 = AbstractC93744aC.A1Z("psk_id_hash", charset);
        A01 = AbstractC93744aC.A1Z("info_hash", charset);
        A04 = AbstractC93744aC.A1Z("secret", charset);
        A02 = AbstractC93744aC.A1Z("key", charset);
        A00 = AbstractC93744aC.A1Z("base_nonce", charset);
    }
}
