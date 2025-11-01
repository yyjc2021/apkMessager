package p000X;

import com.google.common.base.Optional;
import java.nio.ByteBuffer;

/* renamed from: X.35U, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C35U extends C1G3 {
    public static final String A04 = C35U.class.getName();
    public C3IU A00;
    public C68593Bo A01;
    public String A02;
    public InterfaceC12750aj A03;

    public static final Optional A00(AnonymousClass380 anonymousClass380, int i) {
        AnonymousClass381 anonymousClass381;
        int i2;
        if (i != 1) {
            anonymousClass381 = new AnonymousClass381();
            i2 = 6;
            if (i != 2) {
                i2 = 4;
            }
        } else {
            anonymousClass381 = new AnonymousClass381();
            i2 = 8;
        }
        int iA08 = anonymousClass380.A08(i2);
        if (iA08 != 0) {
            int i3 = iA08 + anonymousClass380.A00;
            int i4 = i3 + anonymousClass380.A01.getInt(i3);
            ByteBuffer byteBuffer = anonymousClass380.A01;
            anonymousClass381.A00 = i4;
            anonymousClass381.A01 = byteBuffer;
        } else {
            anonymousClass381 = null;
        }
        return Optional.fromNullable(anonymousClass381);
    }
}
