package p000X;

import java.io.IOException;

/* renamed from: X.12i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C257212i extends IOException {
    public EnumC257112h mDNSResolveStatus;

    public C257212i(EnumC257112h enumC257112h) {
        super(AnonymousClass001.A0Z(enumC257112h, "Status: ", AnonymousClass001.A0k()));
        this.mDNSResolveStatus = enumC257112h;
    }
}
