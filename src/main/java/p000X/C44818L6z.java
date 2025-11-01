package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.L6z */
/* loaded from: classes9.dex */
public final class C44818L6z implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2625$t;
    public final Object A00;

    public C44818L6z(Context context, int i) {
        this.f2625$t = i;
        switch (i) {
            case 9:
            case 17:
            case 20:
            case 30:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                this.A00 = context;
                break;
            default:
                this.A00 = context;
                break;
        }
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f2625$t) {
            case 0:
                return AbstractC272018e.A05(115433);
            case 1:
                return AbstractC272018e.A06(115434);
            case 2:
                return ECG.A0q();
            case 3:
                return ((FbUserSessionImpl) ECI.A0F(((C46824MRo) this.A00).A01)).A00;
            case 4:
                FbUserSession fbUserSession = C19p.A07;
                return C1BN.A06((InterfaceC90234Iy) ((C273418w) this.A00).A00.get());
            case 5:
            case 6:
            case 16:
            case 19:
            case 23:
            default:
                return AbstractC272018e.A05(66265);
            case 7:
                return AbstractC272018e.A05(101243);
            case 8:
                return AbstractC272018e.A05(101242);
            case 9:
                return C59542mx.A00((Context) this.A00);
            case 10:
                C1G8 c1g8A01 = ((C30841Pv) this.A00).A01(C1QL.A0B);
                if (c1g8A01 != null) {
                    return c1g8A01.A01;
                }
                return null;
            case 11:
                return C28231Dh.A01((Context) this.A00, 49241);
            case 12:
                return AbstractC272018e.A06(66264);
            case 13:
                return C273418w.A0D((C273418w) this.A00);
            case 14:
                return ((C106704zl) this.A00).A06.get();
            case 15:
                return AbstractC272018e.A05(98344);
            case 17:
                return C273318u.A05((Context) this.A00, 163865);
            case 18:
                return AbstractC272018e.A05(66272);
            case 20:
                return C273318u.A05((Context) this.A00, 66264);
            case 21:
                return AbstractC93744aC.A0f((C1Ae) this.A00, 66264);
            case 22:
                FbUserSession fbUserSession2 = C19p.A07;
                return AbstractC29061Hl.A06(C1BN.A06(((C3IO) this.A00).A00), 131441);
            case 24:
                return C1C7.A04((AnonymousClass473) this.A00, 16851);
            case 25:
                return C28231Dh.A01(ECF.A0A(((C47940Mqr) this.A00).A00), 132305);
            case 26:
                return AbstractC272018e.A06(69404);
            case 27:
            case 28:
                return AbstractC272018e.A05(65560);
            case 29:
                return AbstractC272018e.A06(65560);
            case 30:
            case 31:
                return AbstractC272018e.A07((Context) this.A00, 69404);
            case 32:
                return AbstractC272018e.A06(69404);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC272018e.A09(((Nwp) this.A00).A02, 66270);
            case 34:
                return C28231Dh.A01(ECF.A0A(((Nwm) this.A00).A00), 132214);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC165627oS.A12((Context) this.A00, 99727);
            case 36:
                return C28231Dh.A01(((NFN) this.A00).A00, 100068);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC165627oS.A12(((MUW) this.A00).A00, 132816);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C28231Dh.A01((Context) this.A00, 132782);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Context context = (Context) this.A00;
                C24750yX.A0F(context);
                return AbstractC165627oS.A12(context, 132782);
        }
    }

    public C44818L6z(Object obj, int i) {
        this.f2625$t = i;
        this.A00 = obj;
    }
}
