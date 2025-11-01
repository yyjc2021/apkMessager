package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation;
import com.facebook.messaging.media.resharehub.p053ui.ReshareHubMediaPreviewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.RestrictUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.DVv */
/* loaded from: classes6.dex */
public final class C28352DVv implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f1368$t;
    public final Object A00;

    @NeverInline
    public C28352DVv(Object obj, int i) {
        this.f1368$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x008c  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        C27231Cr4 c27231Cr4;
        String str;
        IllegalStateException illegalStateExceptionA0O;
        int i2;
        switch (this.f1368$t) {
            case 0:
                iA00 = C0D8.A00(-90380391);
                Activity activity = (Activity) this.A00;
                activity.finish();
                activity.overridePendingTransition(0, 0);
                i = 1035753907;
                C0D8.A01(i, iA00);
                return;
            case 1:
                iA00 = C0D8.A00(-1542178468);
                C24750yX.A0G(intent, 1);
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(AnonymousClass000.A00(49));
                if (parcelableArrayListExtra == null) {
                    i = 177518565;
                } else {
                    Iterator itA0z = C18N.A0z(parcelableArrayListExtra);
                    while (itA0z.hasNext()) {
                        C27362CtR.A00((C27362CtR) this.A00, (ThreadKey) C18N.A0o(itA0z));
                    }
                    i = -2123256050;
                }
                C0D8.A01(i, iA00);
                return;
            case 2:
                iA00 = C0D8.A00(-1499861580);
                C24750yX.A0G(intent, 1);
                B6A b6a = (B6A) this.A00;
                ImmutableList immutableList = B6A.A0Z;
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra(AnonymousClass000.A00(49));
                if (parcelableArrayListExtra2 != null) {
                    CZR czr = b6a.A06;
                    if (czr == null) {
                        str = "groupMembersViewData";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (parcelableArrayListExtra2.contains(czr.A01()) && (c27231Cr4 = b6a.A07) != null) {
                        c27231Cr4.A02.A07.CZq();
                    }
                }
                i = -1988338106;
                C0D8.A01(i, iA00);
                return;
            case 3:
                iA00 = C0D8.A00(-129014010);
                InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation = (InboxSubtabsItemViewBinderImplementation) this.A00;
                if (inboxSubtabsItemViewBinderImplementation.A02 != null && inboxSubtabsItemViewBinderImplementation.A00 != null) {
                    InboxSubtabsItemViewBinderImplementation.A02(inboxSubtabsItemViewBinderImplementation, ((C35331fn) AbstractC29061Hl.A06(inboxSubtabsItemViewBinderImplementation.A04, 69567)).A00);
                }
                i = 1055448637;
                C0D8.A01(i, iA00);
                return;
            case 4:
                iA00 = C0D8.A00(1864293441);
                InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation2 = (InboxSubtabsItemViewBinderImplementation) this.A00;
                if (inboxSubtabsItemViewBinderImplementation2.A02 != null && inboxSubtabsItemViewBinderImplementation2.A00 != null) {
                    InboxSubtabsItemViewBinderImplementation.A02(inboxSubtabsItemViewBinderImplementation2, ((C35331fn) AbstractC29061Hl.A06(inboxSubtabsItemViewBinderImplementation2.A04, 69567)).A00);
                }
                i = 1236554386;
                C0D8.A01(i, iA00);
                return;
            case 5:
                iA00 = C0D8.A00(-953348077);
                final InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation3 = (InboxSubtabsItemViewBinderImplementation) this.A00;
                AbstractC93754aD.A0z(inboxSubtabsItemViewBinderImplementation3.A0D).schedule(new Runnable() { // from class: X.5o8
                    public static final String __redex_internal_original_name = "InboxSubtabsItemViewBinderImplementation$onUserAppEnter$badgeUpdateRunnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C117685g6) AbstractC29061Hl.A06(inboxSubtabsItemViewBinderImplementation3.A04, 66662)).A03(null);
                    }
                }, 500L, TimeUnit.MILLISECONDS);
                i = 541267980;
                C0D8.A01(i, iA00);
                return;
            case 6:
                iA00 = C0D8.A00(-1812358993);
                C24750yX.A0G(intent, 1);
                Parcelable parcelableExtra = intent.getParcelableExtra("reshare_hub_preview_model");
                C23366B5m c23366B5m = (C23366B5m) this.A00;
                if (parcelableExtra == null) {
                    illegalStateExceptionA0O = AnonymousClass001.A0O();
                    i2 = -1441956665;
                    C0D8.A01(i2, iA00);
                    throw illegalStateExceptionA0O;
                }
                MigColorScheme migColorScheme = c23366B5m.A03;
                ThreadKey threadKey = c23366B5m.A02;
                C24750yX.A0G(migColorScheme, 1);
                ReshareHubMediaPreviewFragment reshareHubMediaPreviewFragment = new ReshareHubMediaPreviewFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("media_preview_model", parcelableExtra);
                bundleA0G.putParcelable("color_scheme", migColorScheme);
                bundleA0G.putParcelable("thread_key", threadKey);
                reshareHubMediaPreviewFragment.setArguments(bundleA0G);
                C273418w.A0G(c23366B5m.A0B);
                reshareHubMediaPreviewFragment.A0x(AbstractC22355AkG.A0C(c23366B5m), "resahre_hub_media_preview_fragment");
                i = -1378148146;
                C0D8.A01(i, iA00);
                return;
            case 7:
                iA00 = C0D8.A00(2111620405);
                C24750yX.A0G(intent, 1);
                Message message = (Message) intent.getParcelableExtra("reshare_hub_preview_sent_message");
                C23366B5m c23366B5m2 = (C23366B5m) this.A00;
                InterfaceC44599KzJ interfaceC44599KzJ = c23366B5m2.A00;
                if (interfaceC44599KzJ != null) {
                    if (message == null) {
                        illegalStateExceptionA0O = AnonymousClass001.A0O();
                        i2 = -2112386580;
                        C0D8.A01(i2, iA00);
                        throw illegalStateExceptionA0O;
                    }
                    C5QV c5qv = C5QV.A1B;
                    Integer num = C0RG.A01;
                    Integer num2 = c23366B5m2.A04;
                    if (num2 == null) {
                        str = "entryPoint";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    interfaceC44599KzJ.CvE(c5qv, message, C18O.A1W(num, num2));
                }
                InterfaceC44599KzJ interfaceC44599KzJ2 = c23366B5m2.A00;
                if (interfaceC44599KzJ2 != null) {
                    interfaceC44599KzJ2.AOh(null, C0RG.A0G);
                }
                i = 242199338;
                C0D8.A01(i, iA00);
                return;
            case 8:
                iA00 = C0D8.A00(-1852224181);
                FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = (FilterSegmentedControlItemSupplierImplementation) this.A00;
                C27502CwF c27502CwF = (C27502CwF) C273418w.A0D(filterSegmentedControlItemSupplierImplementation.A04);
                FbUserSession fbUserSession = filterSegmentedControlItemSupplierImplementation.A01;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c27502CwF.A00);
                C28051Cd c28051Cd = C23A.A0S;
                C24750yX.A0D(c28051Cd);
                if (!C18N.A1W(fbSharedPreferencesA0B, c28051Cd) || ((C36711iD) C273418w.A0D(filterSegmentedControlItemSupplierImplementation.A02)).A05(fbUserSession)) {
                    filterSegmentedControlItemSupplierImplementation.A05.A00(C18M.A00(281), "Rerender Segmented Control for Follow Up Filter QP.");
                }
                i = -924857547;
                C0D8.A01(i, iA00);
                return;
            case 9:
                iA00 = C0D8.A00(1355570533);
                C24750yX.A0G(intent, 1);
                if (C24750yX.areEqual(intent.getAction(), "com.facebook.messaging.wellbeing.selfremediation.restrict.common.broadcast.RESTRICT_STATUS_UPDATED")) {
                    intent.getLongExtra("status_user_id", 0L);
                    intent.getBooleanExtra("status_restrict_operation", false);
                    boolean booleanExtra = intent.getBooleanExtra("status_in_progress", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("status_success", false);
                    if (!booleanExtra) {
                        C27551CxK c27551CxK = (C27551CxK) this.A00;
                        E8M e8m = c27551CxK.A06;
                        if (e8m != null) {
                            e8m.BnT(booleanExtra2);
                        }
                        c27551CxK.A02.DGl();
                    }
                }
                i = -1622437674;
                C0D8.A01(i, iA00);
                return;
            case 10:
                iA00 = C0D8.A00(1708859258);
                C24750yX.A0G(intent, 1);
                if (C24750yX.areEqual(intent.getAction(), "com.facebook.messaging.wellbeing.selfremediation.restrict.common.broadcast.RESTRICT_STATUS_UPDATED")) {
                    intent.getLongExtra("status_user_id", 0L);
                    intent.getBooleanExtra("status_restrict_operation", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("status_in_progress", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("status_success", false);
                    if (booleanExtra3) {
                        C27379Ctt c27379Ctt = (C27379Ctt) this.A00;
                        C23905BQi c23905BQi = c27379Ctt.A0C;
                        if (c23905BQi.A07) {
                            C27379Ctt c27379Ctt2 = (C27379Ctt) this.A00;
                            C23905BQi c23905BQi2 = c27379Ctt2.A0C;
                            String strA00 = C27379Ctt.A00(c27379Ctt2, booleanExtra3);
                            FbUserSession fbUserSession2 = c23905BQi2.A00;
                            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = c23905BQi2.A01;
                            String str2 = c23905BQi2.A05;
                            String str3 = c23905BQi2.A03;
                            String str4 = c23905BQi2.A06;
                            Integer num3 = c23905BQi2.A02;
                            C24750yX.A0G(fbUserSession2, 0);
                            C18Q.A0J(1, restrictUserBottomSheetUserModel, str2, str3, str4);
                            C18O.A1P(strA00, 5, num3);
                            C23905BQi c23905BQi3 = new C23905BQi();
                            c23905BQi3.A00 = fbUserSession2;
                            c23905BQi3.A01 = restrictUserBottomSheetUserModel;
                            c23905BQi3.A05 = str2;
                            c23905BQi3.A03 = str3;
                            c23905BQi3.A06 = str4;
                            c23905BQi3.A04 = strA00;
                            c23905BQi3.A07 = false;
                            c23905BQi3.A02 = num3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c27379Ctt2.A0C = c23905BQi3;
                            E8M e8m2 = c27379Ctt2.A09;
                            if (e8m2 != null) {
                                e8m2.BnT(booleanExtra4);
                            }
                            c27379Ctt2.A03.DGl();
                            RestrictUserBottomSheetFragment restrictUserBottomSheetFragment = c27379Ctt2.A0A;
                            if (restrictUserBottomSheetFragment != null) {
                                restrictUserBottomSheetFragment.A0z();
                            }
                        } else {
                            String strA002 = C27379Ctt.A00(c27379Ctt, booleanExtra3);
                            FbUserSession fbUserSession3 = c23905BQi.A00;
                            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel2 = c23905BQi.A01;
                            String str5 = c23905BQi.A05;
                            String str6 = c23905BQi.A03;
                            String str7 = c23905BQi.A06;
                            Integer num4 = c23905BQi.A02;
                            C24750yX.A0G(fbUserSession3, 0);
                            C18Q.A0J(1, restrictUserBottomSheetUserModel2, str5, str6, str7);
                            C18O.A1P(strA002, 5, num4);
                            C23905BQi c23905BQi4 = new C23905BQi();
                            c23905BQi4.A00 = fbUserSession3;
                            c23905BQi4.A01 = restrictUserBottomSheetUserModel2;
                            c23905BQi4.A05 = str5;
                            c23905BQi4.A03 = str6;
                            c23905BQi4.A06 = str7;
                            c23905BQi4.A04 = strA002;
                            c23905BQi4.A07 = true;
                            c23905BQi4.A02 = num4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c27379Ctt.A0C = c23905BQi4;
                            RestrictUserBottomSheetFragment restrictUserBottomSheetFragment2 = c27379Ctt.A0A;
                            if (restrictUserBottomSheetFragment2 != null) {
                                AbstractC22362AkN.A1S(restrictUserBottomSheetFragment2);
                            }
                        }
                    }
                    C0D8.A01(i, iA00);
                    return;
                }
                i = -1580565911;
                C0D8.A01(i, iA00);
                return;
            default:
                InterfaceC50540OXo interfaceC50540OXo = (InterfaceC50540OXo) this.A00;
                if (interfaceC50540OXo != null) {
                    interfaceC50540OXo.CKI();
                    return;
                }
                return;
        }
    }
}
