package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.encryptedbackups.statemanager.model.DeleteBackupException;
import com.encryptedbackups.statemanager.model.RemoveAllDevicesFromBackupException;
import com.encryptedbackups.statemanager.model.RemoveVirtualDeviceException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29061DmW extends AnonymousClass110 implements Function2 {

    /* renamed from: $t */
    public final int f1481$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C29061DmW(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f1481$t = i;
        switch (i) {
            case 0:
                cls = C23330B3z.class;
                str = "updateState(Lcom/facebook/messaging/aibot/botpicker/ugcbot/immersive/activemode/viewmodel/AiBotEmbodimentViewModel$UiState;)V";
                i2 = 4;
                i3 = 2;
                str2 = "updateState";
                break;
            case 1:
                cls = C25714C6l.class;
                str = "handleViewState(Lcom/facebook/messaging/encryptedbackups/setting/viewdata/EncryptedBackupsSettingFragmentViewData$SettingViewStatus;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleViewState";
                break;
            default:
                cls = C25714C6l.class;
                str = "handleEvent(Lcom/facebook/messaging/encryptedbackups/setting/viewdata/EncryptedBackupsSettingFragmentViewData$SettingViewEvent;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleEvent";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x022a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23956BSt c23956BSt;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        C29686Dwf c29686DwfA01;
        int i5;
        String str;
        Context contextRequireContext;
        int i6;
        switch (this.f1481$t) {
            case 0:
                BQV bqv = (BQV) obj;
                C23330B3z c23330B3z = (C23330B3z) this.receiver;
                C27636Cz3 c27636Cz3 = bqv.A03;
                if (bqv.A07 && c27636Cz3 != null) {
                    ((C27204CqZ) c23330B3z.A0E.getValue()).A01.A01(c27636Cz3, false);
                }
                LithoView lithoView = c23330B3z.A03;
                if (lithoView != null) {
                    boolean z2 = bqv.A08;
                    lithoView.setVisibility(AbstractC165627oS.A01(z2 ? 1 : 0));
                    if (z2) {
                        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23330B3z.A0G);
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23330B3z.A09);
                        String str2 = bqv.A05.A0I;
                        Map map = bqv.A01.A0U;
                        if (str2 == null) {
                            z = false;
                            C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                            C24463BgC c24463BgC = new C24463BgC();
                            c24463BgC.A00 = fbUserSessionA0C;
                            c24463BgC.A01 = migColorSchemeA0o;
                            c24463BgC.A02 = str2;
                            c24463BgC.A03 = map;
                            c24463BgC.A04 = z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24463BgC);
                        } else {
                            if (str2.equals(c23330B3z.A07)) {
                                if (System.currentTimeMillis() - c23330B3z.A00 > 3000) {
                                }
                                C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                                C24463BgC c24463BgC2 = new C24463BgC();
                                c24463BgC2.A00 = fbUserSessionA0C;
                                c24463BgC2.A01 = migColorSchemeA0o;
                                c24463BgC2.A02 = str2;
                                c24463BgC2.A03 = map;
                                c24463BgC2.A04 = z;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c24463BgC2);
                            } else {
                                c23330B3z.A07 = str2;
                                c23330B3z.A00 = System.currentTimeMillis();
                            }
                            z = true;
                            C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                            C24463BgC c24463BgC22 = new C24463BgC();
                            c24463BgC22.A00 = fbUserSessionA0C;
                            c24463BgC22.A01 = migColorSchemeA0o;
                            c24463BgC22.A02 = str2;
                            c24463BgC22.A03 = map;
                            c24463BgC22.A04 = z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24463BgC22);
                        }
                        return C0Es.A00;
                    }
                }
                LithoView lithoView2 = c23330B3z.A02;
                if (lithoView2 != null) {
                    LifecycleCoroutineScope lifecycleCoroutineScopeA0E = AbstractC22355AkG.A0E(c23330B3z);
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c23330B3z.A0G);
                    C22606AoP c22606AoP = bqv.A05;
                    String str3 = c22606AoP.A0G;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = c22606AoP.A0J;
                    if (str4 == null) {
                        str4 = "";
                    }
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c23330B3z.A09);
                    ThreadKey threadKey = ((AiThreadIdentifier) c23330B3z.A0D.getValue()).A00;
                    CZ4 cz4 = c22606AoP.A06;
                    CZ4 cz42 = c22606AoP.A05;
                    CZ5 cz5 = c22606AoP.A07;
                    E70 e70 = c22606AoP.A0A;
                    C28551Dcf c28551Dcf = e70 instanceof C28551Dcf ? (C28551Dcf) e70 : null;
                    boolean z3 = bqv.A06;
                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c23330B3z.A0J.getValue(), 24);
                    C18O.A1N(fbUserSessionA0C2, 2, migColorSchemeA0o2);
                    C24820Blx c24820Blx = new C24820Blx();
                    c24820Blx.A0A = lifecycleCoroutineScopeA0E;
                    c24820Blx.A00 = fbUserSessionA0C2;
                    c24820Blx.A07 = str3;
                    c24820Blx.A08 = str4;
                    c24820Blx.A02 = migColorSchemeA0o2;
                    c24820Blx.A01 = threadKey;
                    c24820Blx.A04 = cz4;
                    c24820Blx.A03 = cz42;
                    c24820Blx.A05 = cz5;
                    c24820Blx.A06 = c28551Dcf;
                    c24820Blx.A0B = z3;
                    c24820Blx.A09 = c22615AoZA0w;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView2.A11(c24820Blx);
                }
                LithoView lithoView3 = c23330B3z.A04;
                if (lithoView3 != null && bqv.A09 && (c23956BSt = bqv.A00) != null) {
                    FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(c23330B3z.A0G);
                    MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(c23330B3z.A09);
                    C45761zk c45761zkA0D = AbstractC165617oR.A0D(c23330B3z.A0A);
                    C29067Dmc c29067Dmc = new C29067Dmc(c23330B3z.A0J.getValue(), 2);
                    AbstractC22360AkL.A0x(1, 2, fbUserSessionA0C3, migColorSchemeA0o3, c45761zkA0D);
                    C24462BgB c24462BgB = new C24462BgB();
                    c24462BgB.A00 = fbUserSessionA0C3;
                    c24462BgB.A03 = migColorSchemeA0o3;
                    c24462BgB.A01 = c45761zkA0D;
                    c24462BgB.A02 = c23956BSt;
                    c24462BgB.A04 = c29067Dmc;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView3.A11(c24462BgB);
                }
                return C0Es.A00;
            case 1:
                AbstractC26035CPe abstractC26035CPe = (AbstractC26035CPe) obj;
                C25714C6l c25714C6l = (C25714C6l) this.receiver;
                C24750yX.A0G(abstractC26035CPe, 0);
                if (abstractC26035CPe instanceof C41) {
                    Exception exc = ((C41) abstractC26035CPe).A00;
                    if (!(exc instanceof RemoveAllDevicesFromBackupException)) {
                        if (exc instanceof DeleteBackupException) {
                            C27643CzE c27643CzE = c25714C6l.A01;
                            if (c27643CzE != null) {
                                C25714C6l.A02(c25714C6l, C29686Dwf.A01(c25714C6l, 30), C29686Dwf.A01(c25714C6l, 31), 2132022122, 2132022120, AbstractC93744aC.A0O(c27643CzE.A06).isOngoingFlow(c27643CzE.A02) ? 2132022123 : 2132022119, 2132022121);
                            }
                            str = "settingFlowLogger";
                        } else if (exc instanceof RemoveVirtualDeviceException) {
                            C27643CzE c27643CzE2 = c25714C6l.A01;
                            if (c27643CzE2 != null) {
                                AbstractC93744aC.A0O(c27643CzE2.A06).flowMarkPoint(c27643CzE2.A03, "SETTING_GOOGLE_STORAGE_TURN_OFF_FAILED");
                                i = 2132022221;
                                i2 = 2132022219;
                                i3 = 2132022222;
                                i4 = 2132022220;
                                c29686DwfA01 = C29686Dwf.A01(c25714C6l, 34);
                                i5 = 35;
                            }
                            str = "settingFlowLogger";
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    i = 2132022132;
                    i2 = 2132022130;
                    i3 = 2132022133;
                    i4 = 2132022131;
                    c29686DwfA01 = C29686Dwf.A01(c25714C6l, 38);
                    i5 = 39;
                    C25714C6l.A02(c25714C6l, c29686DwfA01, C29686Dwf.A01(c25714C6l, i5), i, i2, i3, i4);
                }
                return C0Es.A00;
            default:
                C25714C6l c25714C6l2 = (C25714C6l) this.receiver;
                switch (((CKH) obj).ordinal()) {
                    case 0:
                        contextRequireContext = c25714C6l2.requireContext();
                        i6 = 2132022211;
                        AbstractC165607oQ.A1G(contextRequireContext, c25714C6l2.getText(i6), 0);
                        return C0Es.A00;
                    case 1:
                        contextRequireContext = c25714C6l2.requireContext();
                        i6 = 2132022159;
                        AbstractC165607oQ.A1G(contextRequireContext, c25714C6l2.getText(i6), 0);
                        return C0Es.A00;
                    case 2:
                        C27643CzE c27643CzE3 = c25714C6l2.A01;
                        str = "settingFlowLogger";
                        if (c27643CzE3 != null) {
                            AbstractC93744aC.A0O(c27643CzE3.A06).flowMarkPoint(c27643CzE3.A03, "SETTING_GOOGLE_STORAGE_TURN_OFF_SUCCESS");
                            C27643CzE c27643CzE4 = c25714C6l2.A01;
                            if (c27643CzE4 != null) {
                                AbstractC93744aC.A0O(c27643CzE4.A06).flowEndSuccess(c27643CzE4.A03);
                                contextRequireContext = c25714C6l2.requireContext();
                                i6 = 2132022209;
                                AbstractC165607oQ.A1G(contextRequireContext, c25714C6l2.getText(i6), 0);
                                return C0Es.A00;
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    case 3:
                        contextRequireContext = c25714C6l2.requireContext();
                        i6 = 2132022212;
                        AbstractC165607oQ.A1G(contextRequireContext, c25714C6l2.getText(i6), 0);
                        return C0Es.A00;
                    case 4:
                        contextRequireContext = c25714C6l2.requireContext();
                        i6 = 2132022210;
                        AbstractC165607oQ.A1G(contextRequireContext, c25714C6l2.getText(i6), 0);
                        return C0Es.A00;
                    case 5:
                        return C0Es.A00;
                    default:
                        throw C18N.A16();
                }
        }
    }
}
