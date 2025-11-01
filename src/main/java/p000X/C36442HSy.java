package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannedString;
import android.text.TextWatcher;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LiveData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HSy */
/* loaded from: classes8.dex */
public final class C36442HSy extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2099$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36442HSy(Object obj, int i) {
        super(0);
        this.f2099$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2099$t) {
            case 0:
                return new C43240KbR(new C76933hh((C0RO) this.A00));
            case 1:
                return new C43241KbS(new C76933hh((C0RO) this.A00));
            case 2:
                return new C43242KbT(new C76933hh((C0RO) this.A00));
            case 3:
                ((JAW) this.A00).A02.A00 = null;
                break;
            case 4:
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A00;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                    break;
                }
                break;
            case 5:
                AbstractC42831uN.A04(null, (C4D0) ((C2JG) this.A00).A00());
                break;
            case 6:
                return new C51092Nv((C2JG) this.A00, C0AR.A00);
            case 7:
            case 9:
                return ((Function0) this.A00).invoke();
            case 8:
                return ((LiveData) this.A00).getValue();
            case 10:
                ((C40889JWs) this.A00).A02 = null;
                break;
            case 11:
                C40889JWs c40889JWs = (C40889JWs) this.A00;
                AbstractC10740Re abstractC10740Re = c40889JWs.A01;
                if (abstractC10740Re != null) {
                    abstractC10740Re.A00();
                }
                c40889JWs.A01 = null;
                break;
            case 12:
                Context context = (Context) this.A00;
                C24750yX.A0G(context, 0);
                Activity activityA00 = AbstractC460220k.A00(context);
                if (!(activityA00 instanceof ComponentActivity) || activityA00 == null) {
                    throw AnonymousClass001.A0P("Permissions should be called in the context of an Activity");
                }
                return activityA00;
            case 13:
                return new C42299K2e(this.A00, 0);
            case 14:
                C40889JWs c40889JWs2 = (C40889JWs) this.A00;
                return new JYT(AbstractC41084Jbt.A00(c40889JWs2.A03, c40889JWs2.A04));
            case 15:
                C2JG c2jg = (C2JG) this.A00;
                C4D5 c4d5 = (C4D5) c2jg.A00();
                if (c4d5 != null && c4d5.getMarkerId() == 196685) {
                    return null;
                }
                HTL htlA0H = AbstractC22355AkG.A0H(430);
                if (c2jg.A00() != null) {
                    return htlA0H.A0D((C4D5) c2jg.A00());
                }
                return null;
            case 16:
                return new C42644KFn((Function0) this.A00);
            case 17:
                C23018AvX c23018AvX = (C23018AvX) this.A00;
                c23018AvX.A01 = 0;
                c23018AvX.A02 = true;
                c23018AvX.invalidateSelf();
                break;
            case 18:
                ((View) this.A00).setHorizontalScrollBarEnabled(false);
                break;
            case 19:
                JLD jld = ((BtZ) this.A00).A02;
                if (jld != null) {
                    jld.A00 = null;
                    break;
                }
                break;
            case 20:
                ((C2K6) this.A00).A01();
                break;
            case 21:
                C169087vL c169087vL = ((C38596IRn) this.A00).A0J;
                if (c169087vL != null) {
                    c169087vL.A01 = null;
                    break;
                }
                break;
            case 22:
                C37291Hmd c37291Hmd = (C37291Hmd) this.A00;
                TextWatcher textWatcher = c37291Hmd.A01;
                if (textWatcher != null) {
                    c37291Hmd.removeTextChangedListener(textWatcher);
                    c37291Hmd.A01 = null;
                }
                c37291Hmd.A03 = null;
                c37291Hmd.A0B = null;
                c37291Hmd.A0A = null;
                c37291Hmd.A08 = null;
                c37291Hmd.A0D = null;
                c37291Hmd.A09 = null;
                c37291Hmd.setCustomSelectionActionModeCallback(null);
                c37291Hmd.setCustomInsertionActionModeCallback(null);
                c37291Hmd.A0C = null;
                c37291Hmd.A04 = null;
                break;
            case 23:
                return new AtomicReference(((C38596IRn) this.A00).A0L);
            case 24:
                return new AtomicReference(SpannedString.valueOf(((C38596IRn) this.A00).A0L));
            case 25:
                String string = ((C38596IRn) this.A00).A0L.toString();
                C24750yX.A0K(string, C18M.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                return new AtomicReference(string);
            case 26:
                C6G9 c6g9 = (C6G9) this.A00;
                if (c6g9.A01 != 0) {
                    c6g9.A00(0);
                    break;
                }
                break;
            case 27:
                ((NestedScrollView) this.A00).A0B = null;
                break;
            case 28:
                ((LithoScrollView) this.A00).A02 = null;
                break;
            case 29:
                JLH jlh = ((C22828AsM) this.A00).A03;
                if (jlh != null) {
                    jlh.A00 = null;
                    break;
                }
                break;
            case 30:
                ((View) this.A00).setVerticalScrollBarEnabled(false);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC36674HbN.A00(AbstractC22353AkE.A0A(this.A00));
            case 36:
                return AnonymousClass016.A00(C0RG.A0C, new C36442HSy(this.A00, 35));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C25272BtS c25272BtS = (C25272BtS) this.A00;
                return new C41722JmS(c25272BtS.A00, c25272BtS.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C37521HsG c37521HsG = ((KGN) this.A00).A09;
                C2IO.A02(null);
                c37521HsG.A00 = null;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                KGN kgn = (KGN) this.A00;
                C37521HsG c37521HsG2 = kgn.A09;
                c37521HsG2.A02 = KGN.A0K;
                boolean z = kgn.A07.A09;
                C2IO.A02(null);
                c37521HsG2.A03 = z;
                c37521HsG2.A0D(!z);
                JXF jxf = kgn.A0A;
                C2IO.A02(null);
                c37521HsG2.A00 = jxf;
                return AbstractC22352AkD.A0K(new C36442HSy(kgn, 38));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((KGN) this.A00).A05.D3y(null);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                KGN kgn2 = (KGN) this.A00;
                kgn2.A05.D3y(new KAJ(kgn2));
                return AbstractC22352AkD.A0K(new C36442HSy(kgn2, 40));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                KGN kgn3 = (KGN) this.A00;
                JLI jli = new JLI(kgn3);
                C37521HsG c37521HsG3 = kgn3.A09;
                C2IO.A02(null);
                c37521HsG3.A05.add(jli);
                return AbstractC22352AkD.A0K(new C22532AnB(4, jli, kgn3));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                KGN kgn4 = (KGN) this.A00;
                JXF jxf2 = kgn4.A0A;
                int i = jxf2.A01;
                if (i >= 0) {
                    kgn4.A09.A0A(i, Math.max((jxf2.A02 - jxf2.A01) + 1, 1));
                }
                return AbstractC165627oS.A0S(4);
            case 44:
                C120855mo c120855mo = ((C38595IRm) this.A00).A05;
                if (c120855mo != null) {
                    c120855mo.A00 = null;
                    c120855mo.A01 = null;
                    break;
                }
                break;
            case 45:
                ((C52072Sm) this.A00).A00();
                break;
            case 46:
                return AbstractC22352AkD.A0K(new C36442HSy(this.A00, 45));
            case 47:
                return new D53(AbstractC165617oR.A09(this.A00));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Function0 function0 = ((C38595IRm) this.A00).A07;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            case 49:
                C38595IRm c38595IRm = (C38595IRm) this.A00;
                return new C23930BRh(c38595IRm.A02, c38595IRm.A01, c38595IRm.A03, c38595IRm.A00);
        }
        return C0Es.A00;
    }
}
