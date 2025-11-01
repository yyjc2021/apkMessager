package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.8rX */
/* loaded from: classes5.dex */
public final class C187298rX implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f487$t;
    public final Object A00;

    public C187298rX(Context context, int i) {
        this.f487$t = i;
        switch (i) {
            case 0:
            case 12:
            case 23:
            case 27:
            case 28:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
                this.A00 = context;
                break;
            default:
                this.A00 = context;
                break;
        }
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        switch (this.f487$t) {
            case 0:
                Context context = (Context) this.A00;
                C24750yX.A0F(context);
                return AbstractC165627oS.A12(context, 16607);
            case 1:
                return AbstractC272018e.A05(100038);
            case 2:
                return C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 69544);
            case 3:
                return AbstractC272018e.A09(((C106144yo) this.A00).A00, 99389);
            case 4:
                return C28231Dh.A01((Context) this.A00, 49241);
            case 5:
                return AbstractC272018e.A09(((C106504zP) this.A00).A00, 49612);
            case 6:
                return AbstractC272018e.A05(100045);
            case 7:
                return AbstractC272018e.A05(69049);
            case 8:
                return C1C7.A03(null, (AnonymousClass473) this.A00, 132575);
            case 9:
                return C1C7.A03(null, (AnonymousClass473) this.A00, 81959);
            case 10:
                return C1C7.A03(null, (AnonymousClass473) this.A00, 132577);
            case 11:
                return AbstractC272018e.A09(((C106424zH) this.A00).A00, 115615);
            case 12:
                return AbstractC165627oS.A12((Context) this.A00, 65585);
            case 13:
                return AbstractC165627oS.A12(((C6ZO) this.A00).A02, 101205);
            case 14:
                return AbstractC272018e.A09(((C106454zK) this.A00).A00, 99386);
            case 15:
                return AbstractC272018e.A09(((C106464zL) this.A00).A00, 99102);
            case 16:
                return AbstractC272018e.A07(FbInjector.A00(), 69192);
            case 17:
                return AbstractC165617oR.A0l((Fragment) this.A00, 69404);
            case 18:
                return AbstractC272018e.A05(99142);
            case 19:
                C106574zW c106574zW = (C106574zW) this.A00;
                C106134yn c106134yn = C106574zW.A04;
                return AbstractC272018e.A09(c106574zW.A00, 99450);
            case 20:
                i = 114904;
                break;
            case 21:
                i = 98844;
                break;
            case 22:
                return new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) ((FbUserSession) this.A00)).A00);
            case 23:
                Context context2 = (Context) this.A00;
                C24750yX.A0G(context2, 1);
                return C28231Dh.A01(context2, 68139);
            case 24:
                i = 99394;
                break;
            case 25:
                C101044nh c101044nh = (C101044nh) this.A00;
                String str = C101044nh.A0B;
                InterfaceC76673fl interfaceC76673fl = c101044nh.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
                FbUserSession fbUserSession = C19p.A07;
                return C1C7.A03(interfaceC76673fl, C1BN.A06(interfaceC90234Iy), 65744);
            case 26:
                return AbstractC272018e.A05(99103);
            case 27:
                return AbstractC165627oS.A12((Context) this.A00, 101205);
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC165627oS.A12((Context) this.A00, 49309);
            case 29:
                return C28231Dh.A01(AbstractC93734aB.A0B((View) this.A00), 49309);
            case 30:
                return AbstractC165627oS.A12((Context) this.A00, 101250);
            case 31:
                return AbstractC165627oS.A12((Context) this.A00, 69452);
            case 32:
                return AbstractC165627oS.A12((Context) this.A00, 67679);
            case 34:
                return AbstractC165627oS.A12((Context) this.A00, 115562);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66660);
            case 36:
                return C272118f.A01(131168);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC272018e.A09(((C106164yq) this.A00).A00, 131572);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C28231Dh.A01((Context) AbstractC272018e.A09(((C137266bz) this.A00).A01, 66026), 101205);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC272018e.A05(99392);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC272018e.A05(49642);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC272018e.A05(69052);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC272018e.A05(69051);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            default:
                i = 69048;
                break;
            case 45:
                InterfaceC186898qn interfaceC186898qn = ((C8BY) this.A00).A06;
                if (interfaceC186898qn == null) {
                    throw AnonymousClass001.A0O();
                }
                return interfaceC186898qn;
            case 46:
                InterfaceC186898qn interfaceC186898qn2 = ((C8BY) this.A00).A06;
                if (interfaceC186898qn2 == null) {
                    throw AnonymousClass001.A0O();
                }
                return interfaceC186898qn2;
            case 47:
                return C18P.A0b((InterfaceC90164Io) this.A00, 36313355784297568L);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC272018e.A05(131463);
            case 49:
                return AbstractC272018e.A05(83201);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i = 99109;
                break;
            case 51:
                i = 99110;
                break;
            case 52:
                C106194yt c106194yt = (C106194yt) this.A00;
                C106134yn c106134yn2 = C106194yt.A04;
                return AbstractC272018e.A09(c106194yt.A00, 99066);
            case 53:
                return AbstractC272018e.A05(99391);
            case 54:
                return AbstractC272018e.A05(49276);
        }
        return AbstractC93744aC.A0f((C1Ae) this.A00, i);
    }

    public C187298rX(Object obj, int i) {
        this.f487$t = i;
        this.A00 = obj;
    }

    public C187298rX(FbUserSession fbUserSession, int i) {
        this.f487$t = i;
        switch (i) {
            case 8:
            case 9:
            case 10:
                this.A00 = fbUserSession;
                break;
            default:
                this.A00 = fbUserSession;
                break;
        }
    }
}
