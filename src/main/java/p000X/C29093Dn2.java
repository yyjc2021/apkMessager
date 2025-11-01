package p000X;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dn2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29093Dn2 extends C0L1 implements C08Q {
    public C29093Dn2(Object obj) {
        super(4, obj, C23064AwU.class, "onSuggestionSelected", "onSuggestionSelected(Ljava/lang/String;Ljava/lang/String;Lcom/meta/metaai/voicecard/core/model/VoiceCardPromptMode;Lcom/meta/metaai/shared/graphql/model/enums/GraphQLXFBStarterPromptAction;)V", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    @Override // p000X.C08Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C143526nJ c143526nJ;
        ComposerEvent activateCameraEvent;
        AwE awE;
        String str = (String) obj;
        String str2 = (String) obj2;
        C2OO c2oo = (C2OO) obj4;
        AbstractC93764aE.A13(str, str2, obj3);
        C23064AwU c23064AwU = (C23064AwU) this.receiver;
        float f = NestedScrollView.A0T;
        C26945Cm9 c26945Cm9 = c23064AwU.A07;
        if (c26945Cm9 != null) {
            C25694C4p c25694C4p = c26945Cm9.A00;
            if (obj3 == EnumC39785Ius.A04) {
                C143526nJ c143526nJ2 = c25694C4p.A0D;
                C28375DXs c28375DXs = new C28375DXs();
                c28375DXs.A00 = str;
                c28375DXs.A01 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c143526nJ2.ARc(c28375DXs);
            } else {
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = str;
                AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz, C0RG.A15, str2);
                if (c2oo != null && c2oo.ordinal() == 6) {
                    c25694C4p.A0I.getValue();
                    Context context = c25694C4p.A00;
                    C24750yX.A0G(context, 0);
                    if (str.equals(C18N.A0t(context, 2132026575))) {
                        C0X0 c0x0BjJ = c25694C4p.A0G.BjJ();
                        if (c0x0BjJ != null) {
                            ((CWZ) C273418w.A0D(c25694C4p.A05)).A00(context, c0x0BjJ, C2ON.A01, c25694C4p.A08, c113905Vz, AbstractC22352AkD.A0v(c25694C4p.A0D, 43));
                        }
                        awE = ((AbstractC142366lK) c25694C4p).A05;
                        if (awE != null) {
                        }
                    }
                } else if (c2oo == C2OO.SEND_PHOTO_MESSAGE) {
                    C273418w.A0G(c25694C4p.A03);
                    if (C18N.A1X(C1CO.A0B(c25694C4p.A01, 0), 36323964355564602L)) {
                        c143526nJ = c25694C4p.A0D;
                        c143526nJ.ARc(C7VS.A00(str));
                        activateCameraEvent = new ActivateCameraEvent(false);
                    }
                    c143526nJ.ARc(activateCameraEvent);
                    awE = ((AbstractC142366lK) c25694C4p).A05;
                    if (awE != null) {
                        AwE.A03(awE, false, true, false);
                    }
                }
                c143526nJ = c25694C4p.A0D;
                activateCameraEvent = AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A00), null);
                c143526nJ.ARc(activateCameraEvent);
                awE = ((AbstractC142366lK) c25694C4p).A05;
                if (awE != null) {
                }
            }
        }
        return C0Es.A00;
    }
}
