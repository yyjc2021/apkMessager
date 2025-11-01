package p000X;

import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Pcx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52146Pcx extends IOException {
    public EnumC39776Iuj type;

    public C52146Pcx() {
        super(AnonymousClass001.A0Z(null, "closed remotely. type=", AnonymousClass001.A0k()));
        this.type = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
