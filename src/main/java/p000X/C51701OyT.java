package p000X;

import com.facebook.cameracore.mediapipeline.services.avatars.AvatarsNativeInputDelegate;
import redex.C$StoreFenceHelper;

/* renamed from: X.OyT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51701OyT extends AbstractC53982QkK {
    public static final C48619NCr A05 = new C48619NCr(EnumC52240Phk.A04);
    public InterfaceC55859RrC A00;
    public AvatarsNativeInputDelegate A01 = null;
    public Integer A02;
    public String A03;
    public String A04;

    public C51701OyT(InterfaceC55859RrC interfaceC55859RrC, Integer num, String str, String str2) {
        this.A04 = str;
        this.A03 = str2;
        this.A02 = num;
        this.A00 = interfaceC55859RrC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
