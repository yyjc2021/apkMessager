package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.composerbutton.composertoolbarbutton.ComposeButtonTabButtonImplementation;
import com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton.FacebookButtonTabButtonImplementation;
import com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.settingsbutton.settingstoolbarbutton.SettingsToolBarButtonImplementation;
import com.facebook.messaging.nativepagereply.filters.bottomsheet.BusinessInboxFiltersBottomSheetDialogFragment;
import com.facebook.messaging.nativepagereply.plugins.adscreation.tabtoolbarbutton.adstoolbarbutton.AdsButtonTabButtonImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.tabtoolbarbutton.BusinessInboxFiltersTabButtonImplementation;
import com.facebook.messaging.publicchats.plugins.inboxtoolbar.biimchannelcreationtabbutton.BiimChannelCreationTabButtonImplementation;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1zJ */
/* loaded from: classes2.dex */
public final class C45511zJ {
    public final InterfaceC89354Es A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C45511zJ(final Context context, final C0X0 c0x0, final FbUserSession fbUserSession, final InterfaceC875145m interfaceC875145m, final InterfaceC883249o interfaceC883249o, final MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, final MigColorScheme migColorScheme, final C33901cz c33901cz, String str) {
        InterfaceC89354Es c34722GeF;
        switch (str.hashCode()) {
            case -2078189475:
                if (str.equals("MontageToolbarButtons")) {
                    c34722GeF = new EEF(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz);
                    break;
                }
                throw C18P.A0h(str);
            case -1948046860:
                if (str.equals("PrivateReplyTabToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3Oz
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A03 = fbUserSession;
                            this.A02 = c0x0;
                            this.A06 = interfaceC883249o;
                            this.A05 = interfaceC875145m;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A09 = migColorScheme;
                            this.A0A = c33901cz;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1756334395:
                if (str.equals("LoadingScreenToolbarButton")) {
                    c34722GeF = new C34723GeG(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz);
                    break;
                }
                throw C18P.A0h(str);
            case -1756302858:
                if (str.equals("Unused")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3P0
                        public SettingsToolBarButtonImplementation A01;
                        public Object A02;
                        public final Context A03;
                        public final C0X0 A04;
                        public final FbUserSession A05;
                        public final InterfaceC875145m A07;
                        public final InterfaceC883249o A08;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A0A;
                        public final MigColorScheme A0B;
                        public final C33901cz A0C;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A09 = C1YE.A01;

                        {
                            this.A03 = context;
                            this.A05 = fbUserSession;
                            this.A04 = c0x0;
                            this.A08 = interfaceC883249o;
                            this.A07 = interfaceC875145m;
                            this.A0A = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A0B = migColorScheme;
                            this.A0C = c33901cz;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0050 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x003a, B:19:0x004b, B:21:0x0052, B:20:0x0050, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:33:0x0012, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A09;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.settingsbutton.settingstoolbarbutton.SettingsToolBarButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.inbox.tab.plugins.core.InboxTabCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC34561eA.A00 != i || (bool = AbstractC34561eA.A01) == null) ? AbstractC34561eA.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (this.A07 != null) {
                                                Context context2 = this.A03;
                                                C24750yX.A0H(context2, 1, fbUserSession2);
                                                SettingsToolBarButtonImplementation settingsToolBarButtonImplementation = new SettingsToolBarButtonImplementation();
                                                settingsToolBarButtonImplementation.A00 = context2;
                                                settingsToolBarButtonImplementation.A01 = fbUserSession2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A01 = settingsToolBarButtonImplementation;
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A02 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A02 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A02 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A09;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "getTabToolbarButtonModel");
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                                if (A00()) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.settingsbutton.settingstoolbarbutton.SettingsToolBarButtonImplementation", "getTabToolbarButtonModel");
                                        try {
                                            SettingsToolBarButtonImplementation settingsToolBarButtonImplementation = this.A01;
                                            Context context2 = settingsToolBarButtonImplementation.A00;
                                            String string = context2.getString(2132032966);
                                            if (string == null) {
                                                C2N6.A07(string, "contentDescription");
                                                throw C0RU.createAndThrow();
                                            }
                                            arrayListA0u.add(new C45911zz(null, null, AbstractC45751zj.A00(context2, settingsToolBarButtonImplementation.A01, EnumC34131dQ.A6h), null, null, null, string, "UserSettingsButton"));
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        C18P.A18(c1ye);
                                    }
                                }
                                while (true) {
                                    int size = arrayListA0u.size();
                                    int i3 = this.A00;
                                    int i4 = i3;
                                    if (i3 == -1) {
                                        ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                                        this.A00 = A1N2;
                                        i4 = A1N2;
                                    }
                                    if (size >= i4) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A09;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onClick");
                            try {
                                if (str2.equals("UserSettingsButton") && A00()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.settingsbutton.settingstoolbarbutton.SettingsToolBarButtonImplementation", "onClick");
                                    try {
                                        try {
                                            SettingsToolBarButtonImplementation settingsToolBarButtonImplementation = this.A01;
                                            ((GRh) C272118f.A01(101295)).A04(settingsToolBarButtonImplementation.A01, C0RG.A00, null, true);
                                            AbstractC272018e.A05(148076);
                                            Context context2 = settingsToolBarButtonImplementation.A00;
                                            C24750yX.A0G(context2, 1);
                                            AbstractC10200Or.A09(context2, C18N.A0E(context2, MessengerMePreferenceActivity.class));
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A09);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A09);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A09);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1405529455:
                if (str.equals("MarketplaceToolbarButtons")) {
                    c34722GeF = new C34721GeE(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz);
                    break;
                }
                throw C18P.A0h(str);
            case -1209894821:
                if (str.equals("FriendsToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3Ov
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A03 = fbUserSession;
                            this.A02 = c0x0;
                            this.A06 = interfaceC883249o;
                            this.A05 = interfaceC875145m;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A09 = migColorScheme;
                            this.A0A = c33901cz;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1115879403:
                if (str.equals("PeopleToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3Oy
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A03 = fbUserSession;
                            this.A02 = c0x0;
                            this.A06 = interfaceC883249o;
                            this.A05 = interfaceC875145m;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A09 = migColorScheme;
                            this.A0A = c33901cz;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -756966428:
                if (str.equals("GardensToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3Ow
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A03 = fbUserSession;
                            this.A02 = c0x0;
                            this.A06 = interfaceC883249o;
                            this.A05 = interfaceC875145m;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A09 = migColorScheme;
                            this.A0A = c33901cz;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -240711525:
                if (str.equals("CallsToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3Os
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A03 = fbUserSession;
                            this.A02 = c0x0;
                            this.A06 = interfaceC883249o;
                            this.A05 = interfaceC875145m;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A09 = migColorScheme;
                            this.A0A = c33901cz;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -140719731:
                if (str.equals("CommunitiesToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.3Ot
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A03 = fbUserSession;
                            this.A02 = c0x0;
                            this.A06 = interfaceC883249o;
                            this.A05 = interfaceC875145m;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig;
                            this.A09 = migColorScheme;
                            this.A0A = c33901cz;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -26620020:
                if (str.equals("InboxToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context, c0x0, fbUserSession, interfaceC875145m, interfaceC883249o, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz) { // from class: X.1zK
                        public FacebookButtonTabButtonImplementation A01;
                        public AdsButtonTabButtonImplementation A02;
                        public BusinessInboxFiltersTabButtonImplementation A03;
                        public BiimChannelCreationTabButtonImplementation A04;
                        public Object A05;
                        public Object A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public Object A0B;
                        public Object A0C;
                        public Object A0D;
                        public Object A0E;
                        public Object A0F;
                        public Object A0G;
                        public Object A0H;
                        public final Context A0I;
                        public final C0X0 A0J;
                        public final FbUserSession A0K;
                        public final InterfaceC875145m A0M;
                        public final InterfaceC883249o A0N;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A0P;
                        public final MigColorScheme A0Q;
                        public final C33901cz A0R;
                        public final C4H2 A0L = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0O = C1YE.A01;

                        public C45521zK(final Context context2, final C0X0 c0x02, final FbUserSession fbUserSession2, final InterfaceC875145m interfaceC875145m2, final InterfaceC883249o interfaceC883249o2, final MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2, final MigColorScheme migColorScheme2, final C33901cz c33901cz2) {
                            this.A0I = context2;
                            this.A0K = fbUserSession2;
                            this.A0J = c0x02;
                            this.A0N = interfaceC883249o2;
                            this.A0M = interfaceC875145m2;
                            this.A0P = multiSelectBroadcastReceiver$BulkActionsConfig2;
                            this.A0Q = migColorScheme2;
                            this.A0R = c33901cz2;
                        }

                        private int A00() {
                            int i = this.A00;
                            if (i == -1) {
                                i = A04() ? 1 : 0;
                                if (A0D()) {
                                    i++;
                                }
                                if (A0B()) {
                                    i++;
                                }
                                if (A0C()) {
                                    i++;
                                }
                                if (A06()) {
                                    i++;
                                }
                                if (A05()) {
                                    i++;
                                }
                                if (A07()) {
                                    i++;
                                }
                                if (A08()) {
                                    i++;
                                }
                                if (A09()) {
                                    i++;
                                }
                                if (A0A()) {
                                    i++;
                                }
                                if (A0E()) {
                                    i++;
                                }
                                if (A0F()) {
                                    i++;
                                }
                                if (A0G()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            return i;
                        }

                        public static BusinessInboxFiltersTabButtonImplementation A01(Context context2, C0X0 c0x02, FbUserSession fbUserSession2) {
                            C24750yX.A0G(context2, 1);
                            BusinessInboxFiltersTabButtonImplementation businessInboxFiltersTabButtonImplementation = new BusinessInboxFiltersTabButtonImplementation();
                            businessInboxFiltersTabButtonImplementation.A00 = context2;
                            businessInboxFiltersTabButtonImplementation.A01 = c0x02;
                            businessInboxFiltersTabButtonImplementation.A02 = fbUserSession2;
                            businessInboxFiltersTabButtonImplementation.A05 = C273318u.A00(98637);
                            businessInboxFiltersTabButtonImplementation.A04 = C273318u.A01(context2, 101325);
                            businessInboxFiltersTabButtonImplementation.A06 = new C57162hE();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return businessInboxFiltersTabButtonImplementation;
                        }

                        @NeverInline
                        public static BiimChannelCreationTabButtonImplementation A02(Context context2, FbUserSession fbUserSession2, InterfaceC875145m interfaceC875145m2) {
                            C24750yX.A0G(context2, 1);
                            BiimChannelCreationTabButtonImplementation biimChannelCreationTabButtonImplementation = new BiimChannelCreationTabButtonImplementation();
                            biimChannelCreationTabButtonImplementation.A00 = context2;
                            biimChannelCreationTabButtonImplementation.A02 = interfaceC875145m2;
                            biimChannelCreationTabButtonImplementation.A01 = fbUserSession2;
                            biimChannelCreationTabButtonImplementation.A03 = C273518x.A00(68126);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return biimChannelCreationTabButtonImplementation;
                        }

                        public static final void A03(Context context2, EnumC680638i enumC680638i) {
                            Intent intentA08 = AnonymousClass001.A08("INBOX_MULTI_SELECT_BULK_ACTION_BUTTON_CLICKED");
                            intentA08.putExtra("extra_multi_select_bulk_action_button", enumC680638i);
                            C18Q.A0K(context2, intentA08);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:89:0x00b7 A[Catch: Exception -> 0x00c3, all -> 0x00c9, TryCatch #2 {Exception -> 0x00c3, blocks: (B:62:0x0013, B:64:0x001b, B:82:0x0083, B:84:0x009c, B:86:0x00a9, B:88:0x00b4, B:90:0x00b9, B:89:0x00b7, B:65:0x0020, B:67:0x0026, B:69:0x002a, B:70:0x002f, B:80:0x007b, B:73:0x0035, B:79:0x0078, B:94:0x00bf, B:95:0x00c2), top: B:111:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A04() {
                            boolean zBooleanValue;
                            Boolean bool;
                            if (this.A05 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.aihomebutton.aihometoolbarbutton.AiHomeButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.aihomebutton.AiHomeButtonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45541zM.A00;
                                            if (i2 != i || (bool = AbstractC45541zM.A01) == null) {
                                                if (AbstractC45541zM.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.aihomebutton.AiHomeButtonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC272018e.A05(67980);
                                                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                            C24750yX.A0C(contextA00);
                                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                            FbUserSession fbUserSession2 = C19p.A07;
                                                            C1BN.A06(interfaceC90234Iy);
                                                            AbstractC45541zM.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156605515374011L));
                                                            AbstractC45541zM.A00 = i;
                                                        } finally {
                                                            c1ye.A01();
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AbstractC45541zM.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            C24750yX.A0G(this.A0K, 0);
                                            C4A5 c4a5A03 = C1CO.A03();
                                            if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                                                Object obj = (mobileConfigUnsafeContext.Ac4(72340211476140510L) && mobileConfigUnsafeContext.Ac4(72340211476730341L)) ? C1Y5.A02 : C1Y5.A03;
                                                this.A05 = obj;
                                                long j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, -1763805368);
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A05 = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A05 != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:100:0x007b A[Catch: Exception -> 0x00a3, all -> 0x00a9, TryCatch #3 {Exception -> 0x00a3, blocks: (B:73:0x0013, B:75:0x001b, B:89:0x0050, B:91:0x005a, B:93:0x005e, B:95:0x0062, B:98:0x006c, B:100:0x007b, B:106:0x0088, B:108:0x0097, B:109:0x0099, B:114:0x00a2, B:105:0x0085, B:76:0x0020, B:78:0x0026, B:80:0x002a, B:81:0x002f, B:87:0x0048, B:84:0x0035, B:86:0x0045, B:113:0x009f), top: B:132:0x0013, outer: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:105:0x0085 A[Catch: Exception -> 0x00a3, all -> 0x00a9, TRY_ENTER, TryCatch #3 {Exception -> 0x00a3, blocks: (B:73:0x0013, B:75:0x001b, B:89:0x0050, B:91:0x005a, B:93:0x005e, B:95:0x0062, B:98:0x006c, B:100:0x007b, B:106:0x0088, B:108:0x0097, B:109:0x0099, B:114:0x00a2, B:105:0x0085, B:76:0x0020, B:78:0x0026, B:80:0x002a, B:81:0x002f, B:87:0x0048, B:84:0x0035, B:86:0x0045, B:113:0x009f), top: B:132:0x0013, outer: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:123:0x00b6  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A05() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A06 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.bulkarchivethreadsbutton.bulkarchivethreadstoolbarbutton.BulkArchiveThreadsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.bulkarchivethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkarchivethreadsbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45681zc.A00;
                                            if (i2 != i || (bool = AbstractC45681zc.A01) == null) {
                                                if (AbstractC45681zc.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.bulkarchivethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkarchivethreadsbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45681zc.A01 = true;
                                                            AbstractC45681zc.A00 = i;
                                                            c1ye.A01();
                                                        } catch (Throwable th) {
                                                            c1ye.A01();
                                                            throw th;
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AbstractC45681zc.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            FbUserSession fbUserSession2 = this.A0K;
                                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            if (multiSelectBroadcastReceiver$BulkActionsConfig2 == null || !multiSelectBroadcastReceiver$BulkActionsConfig2.A06 || multiSelectBroadcastReceiver$BulkActionsConfig2.A00 <= 0) {
                                                obj = C1Y5.A03;
                                                this.A06 = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, -1763805368);
                                                }
                                            } else if (multiSelectBroadcastReceiver$BulkActionsConfig2.A01) {
                                                try {
                                                    C272118f.A01(67967);
                                                    if (C18N.A1X(C1CO.A08(), 36324140446471418L)) {
                                                        if (multiSelectBroadcastReceiver$BulkActionsConfig2.A02) {
                                                            C272118f.A01(67967);
                                                            if (C18N.A1X(C1CO.A08(), 36324140446536955L)) {
                                                            }
                                                            this.A06 = obj;
                                                            j = c1ye.A00;
                                                            if (Systrace.A0F(j)) {
                                                            }
                                                        }
                                                        obj = C1Y5.A02;
                                                        this.A06 = obj;
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A06 = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th3) {
                                    C18P.A17(c1ye);
                                    throw th3;
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        private boolean A06() {
                            boolean zBooleanValue;
                            Boolean bool;
                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2;
                            if (this.A07 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.bulkdeletethreadsbutton.bulkdeletethreadstoolbarbutton.BulkDeleteThreadsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.bulkdeletethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkdeletethreadsbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45671zb.A00;
                                            if (i2 != i || (bool = AbstractC45671zb.A01) == null) {
                                                if (AbstractC45671zb.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.bulkdeletethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkdeletethreadsbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45671zb.A01 = true;
                                                            AbstractC45671zb.A00 = i;
                                                        } finally {
                                                            c1ye.A01();
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AbstractC45671zb.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        this.A07 = (!zBooleanValue || (multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P) == null || !multiSelectBroadcastReceiver$BulkActionsConfig2.A06 || multiSelectBroadcastReceiver$BulkActionsConfig2.A01 || multiSelectBroadcastReceiver$BulkActionsConfig2.A02 || multiSelectBroadcastReceiver$BulkActionsConfig2.A04) ? C1Y5.A03 : C1Y5.A02;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A07 = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:100:0x0088 A[Catch: Exception -> 0x00bc, all -> 0x00c2, TryCatch #1 {Exception -> 0x00bc, blocks: (B:70:0x0013, B:72:0x001b, B:86:0x0050, B:90:0x005e, B:92:0x006a, B:94:0x006e, B:96:0x0072, B:98:0x0076, B:104:0x009e, B:106:0x00b0, B:107:0x00b2, B:100:0x0088, B:102:0x008c, B:89:0x005b, B:73:0x0020, B:75:0x0026, B:77:0x002a, B:78:0x002f, B:84:0x0048, B:81:0x0035, B:83:0x0045, B:111:0x00b8, B:112:0x00bb), top: B:126:0x0013, outer: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:104:0x009e A[Catch: Exception -> 0x00bc, all -> 0x00c2, TryCatch #1 {Exception -> 0x00bc, blocks: (B:70:0x0013, B:72:0x001b, B:86:0x0050, B:90:0x005e, B:92:0x006a, B:94:0x006e, B:96:0x0072, B:98:0x0076, B:104:0x009e, B:106:0x00b0, B:107:0x00b2, B:100:0x0088, B:102:0x008c, B:89:0x005b, B:73:0x0020, B:75:0x0026, B:77:0x002a, B:78:0x002f, B:84:0x0048, B:81:0x0035, B:83:0x0045, B:111:0x00b8, B:112:0x00bb), top: B:126:0x0013, outer: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:121:0x00cf  */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x005b A[Catch: Exception -> 0x00bc, all -> 0x00c2, TryCatch #1 {Exception -> 0x00bc, blocks: (B:70:0x0013, B:72:0x001b, B:86:0x0050, B:90:0x005e, B:92:0x006a, B:94:0x006e, B:96:0x0072, B:98:0x0076, B:104:0x009e, B:106:0x00b0, B:107:0x00b2, B:100:0x0088, B:102:0x008c, B:89:0x005b, B:73:0x0020, B:75:0x0026, B:77:0x002a, B:78:0x002f, B:84:0x0048, B:81:0x0035, B:83:0x0045, B:111:0x00b8, B:112:0x00bb), top: B:126:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A07() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A08 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.bulkhidethreadsbutton.bulkhidethreadstoolbarbutton.BulkHideThreadsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.bulkhidethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkhidethreadsbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45691zd.A00;
                                            if (i2 != i || (bool = AbstractC45691zd.A01) == null) {
                                                if (AbstractC45691zd.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.bulkhidethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkhidethreadsbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45691zd.A01 = true;
                                                            AbstractC45691zd.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC45691zd.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            FbUserSession fbUserSession2 = this.A0K;
                                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            if (multiSelectBroadcastReceiver$BulkActionsConfig2 != null) {
                                                C271818c c271818c = new C271818c(67967);
                                                if (!multiSelectBroadcastReceiver$BulkActionsConfig2.A06 || multiSelectBroadcastReceiver$BulkActionsConfig2.A03 || multiSelectBroadcastReceiver$BulkActionsConfig2.A01) {
                                                    obj = C1Y5.A03;
                                                    this.A08 = obj;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, -1763805368);
                                                    }
                                                } else if (multiSelectBroadcastReceiver$BulkActionsConfig2.A02) {
                                                    c271818c.get();
                                                    if (!C18N.A1X(C1CO.A08(), 36324140446078196L)) {
                                                        if (multiSelectBroadcastReceiver$BulkActionsConfig2.A04) {
                                                            c271818c.get();
                                                            if (C18N.A1X(C1CO.A08(), 36324140446143733L)) {
                                                                c271818c.get();
                                                                if (C18N.A1X(C1CO.A08(), 36324140445095149L)) {
                                                                    obj = C1Y5.A02;
                                                                }
                                                                this.A08 = obj;
                                                                j = c1ye.A00;
                                                                if (Systrace.A0F(j)) {
                                                                }
                                                            }
                                                        }
                                                        obj = C1Y5.A03;
                                                        this.A08 = obj;
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A08 = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A08() {
                            boolean zBooleanValue;
                            Boolean bool;
                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2;
                            if (this.A09 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.bulkleavethreadsbutton.bulkleavethreadstoolbarbutton.BulkLeaveThreadsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.bulkleavethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkleavethreadsbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45701ze.A00;
                                            if (i2 != i || (bool = AbstractC45701ze.A01) == null) {
                                                if (AbstractC45701ze.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.bulkleavethreadsbutton.InboxTabCoreTabtoolbarbuttonBulkleavethreadsbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45701ze.A01 = true;
                                                            AbstractC45701ze.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC45701ze.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        this.A09 = (!zBooleanValue || (multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P) == null || !multiSelectBroadcastReceiver$BulkActionsConfig2.A06 || multiSelectBroadcastReceiver$BulkActionsConfig2.A03 || multiSelectBroadcastReceiver$BulkActionsConfig2.A04 || !(multiSelectBroadcastReceiver$BulkActionsConfig2.A01 || multiSelectBroadcastReceiver$BulkActionsConfig2.A02)) ? C1Y5.A03 : C1Y5.A02;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A09 = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A09() {
                            boolean zBooleanValue;
                            Boolean bool;
                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2;
                            if (this.A0A == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.bulkreadthreadsbutton.bulkreadthreadstoolbarbutton.BulkReadThreadsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.bulkreadthreadsbutton.InboxTabCoreTabtoolbarbuttonBulkreadthreadsbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45711zf.A00;
                                            if (i2 != i || (bool = AbstractC45711zf.A01) == null) {
                                                if (AbstractC45711zf.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.bulkreadthreadsbutton.InboxTabCoreTabtoolbarbuttonBulkreadthreadsbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45711zf.A01 = true;
                                                            AbstractC45711zf.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC45711zf.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        this.A0A = (zBooleanValue && (multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P) != null && multiSelectBroadcastReceiver$BulkActionsConfig2.A06 && (multiSelectBroadcastReceiver$BulkActionsConfig2.A00 == 0 || multiSelectBroadcastReceiver$BulkActionsConfig2.A05)) ? C1Y5.A02 : C1Y5.A03;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A0A = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        private boolean A0A() {
                            boolean zBooleanValue;
                            Boolean bool;
                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2;
                            if (this.A0B == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.bulkunreadthreadsbutton.bulkunreadthreadstoolbarbutton.BulkUnreadThreadsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.bulkunreadthreadsbutton.InboxTabCoreTabtoolbarbuttonBulkunreadthreadsbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45721zg.A00;
                                            if (i2 != i || (bool = AbstractC45721zg.A01) == null) {
                                                if (AbstractC45721zg.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.bulkunreadthreadsbutton.InboxTabCoreTabtoolbarbuttonBulkunreadthreadsbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45721zg.A01 = true;
                                                            AbstractC45721zg.A00 = i;
                                                        } finally {
                                                            c1ye.A01();
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AbstractC45721zg.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        this.A0B = (zBooleanValue && (multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P) != null && multiSelectBroadcastReceiver$BulkActionsConfig2.A06 && multiSelectBroadcastReceiver$BulkActionsConfig2.A00 != 0 && (multiSelectBroadcastReceiver$BulkActionsConfig2.A05 ^ true)) ? C1Y5.A02 : C1Y5.A03;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A0B = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:106:0x00cf A[Catch: Exception -> 0x00f6, all -> 0x00fc, TryCatch #2 {Exception -> 0x00f6, blocks: (B:73:0x0013, B:75:0x001b, B:102:0x00ae, B:104:0x00cb, B:108:0x00d4, B:110:0x00e3, B:112:0x00ec, B:107:0x00d1, B:106:0x00cf, B:76:0x0021, B:78:0x0027, B:80:0x002b, B:81:0x0030, B:100:0x00a6, B:84:0x0036, B:99:0x00a3, B:116:0x00f2, B:117:0x00f5), top: B:133:0x0013, outer: #3 }] */
                        /* JADX WARN: Removed duplicated region for block: B:126:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:97:0x009a  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0B() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0C == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.composerbutton.composertoolbarbutton.ComposeButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.composerbutton.ComposerButtonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45581zQ.A00;
                                            if (i2 != i || (bool = AbstractC45581zQ.A01) == null) {
                                                if (AbstractC45581zQ.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.composerbutton.ComposerButtonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC272018e.A05(67980);
                                                            C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                                                            FbUserSession fbUserSession2 = C19p.A07;
                                                            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                            C24750yX.A0C(contextA00);
                                                            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552));
                                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156605514653112L)) {
                                                                boolean z = c34331dm.A03(fbUserSessionA06, 36);
                                                                AbstractC45581zQ.A01 = Boolean.valueOf(z);
                                                                AbstractC45581zQ.A00 = i;
                                                            }
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC45581zQ.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            FbUserSession fbUserSession3 = this.A0K;
                                            Context context2 = this.A0I;
                                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P;
                                            C24750yX.A0G(fbUserSession3, 0);
                                            C24750yX.A0G(context2, 1);
                                            AbstractC272018e.A05(67981);
                                            C271918d c271918d = new C271918d(99214);
                                            if (multiSelectBroadcastReceiver$BulkActionsConfig2 == null || !multiSelectBroadcastReceiver$BulkActionsConfig2.A06) {
                                                if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                                    c271918d.get();
                                                    if (!GJT.A00(fbUserSession3)) {
                                                        obj = C1Y5.A03;
                                                    }
                                                    this.A0C = obj;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, -1763805368);
                                                    }
                                                }
                                                obj = C1Y5.A02;
                                                this.A0C = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A0C = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:106:0x00d3 A[Catch: Exception -> 0x00df, all -> 0x00e5, TryCatch #0 {Exception -> 0x00df, blocks: (B:71:0x0013, B:73:0x001b, B:87:0x0050, B:89:0x0060, B:91:0x0064, B:93:0x0073, B:95:0x007f, B:97:0x0094, B:99:0x00a5, B:101:0x00b6, B:103:0x00bc, B:105:0x00c9, B:107:0x00d5, B:106:0x00d3, B:74:0x0020, B:76:0x0026, B:78:0x002a, B:79:0x002f, B:85:0x0048, B:82:0x0035, B:84:0x0045, B:111:0x00db, B:112:0x00de), top: B:126:0x0013, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:121:0x00f2  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0C() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0D == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton.FacebookButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.facebookbutton.InboxTabCoreTabtoolbarbuttonFacebookbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45591zS.A00;
                                            if (i2 != i || (bool = AbstractC45591zS.A01) == null) {
                                                if (AbstractC45591zS.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.facebookbutton.InboxTabCoreTabtoolbarbuttonFacebookbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45591zS.A01 = true;
                                                            AbstractC45591zS.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC45591zS.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            Context context2 = this.A0I;
                                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P;
                                            FbUserSession fbUserSession2 = this.A0K;
                                            C24750yX.A0G(context2, 0);
                                            C24750yX.A0G(fbUserSession2, 2);
                                            if (multiSelectBroadcastReceiver$BulkActionsConfig2 == null || multiSelectBroadcastReceiver$BulkActionsConfig2.A06 || ((C1YA) C272118f.A01(67656)).A00()) {
                                                obj = C1Y5.A03;
                                                this.A0D = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, -1763805368);
                                                }
                                            } else {
                                                C272118f.A01(67653);
                                                if (!C34431dw.A00(fbUserSession2)) {
                                                    C272118f.A01(67418);
                                                    if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue() && (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324492632544878L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229383260822L))) {
                                                        if (AbstractC31971Xk.A00(context2)) {
                                                            AbstractC272018e.A08(context2, null, 98777);
                                                            if (!C113635Ur.A01(fbUserSession2)) {
                                                            }
                                                            this.A0D = obj;
                                                            j = c1ye.A00;
                                                            if (Systrace.A0F(j)) {
                                                            }
                                                        }
                                                        this.A01 = new FacebookButtonTabButtonImplementation(fbUserSession2, context2);
                                                        obj = C1Y5.A02;
                                                        this.A0D = obj;
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A0D = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0D != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:109:0x00de  */
                        /* JADX WARN: Removed duplicated region for block: B:83:0x005a A[Catch: Exception -> 0x00cb, all -> 0x00d1, TryCatch #1 {Exception -> 0x00cb, blocks: (B:64:0x0013, B:66:0x001b, B:80:0x0050, B:84:0x005d, B:86:0x0069, B:88:0x0078, B:90:0x008c, B:92:0x009e, B:94:0x00b0, B:95:0x00c1, B:83:0x005a, B:67:0x0020, B:69:0x0026, B:71:0x002a, B:72:0x002f, B:78:0x0048, B:75:0x0035, B:77:0x0045, B:99:0x00c7, B:100:0x00ca), top: B:114:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0D() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0E == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inbox.tab.core.tabtoolbarbutton.multiselectbutton.multiselecttoolbarbutton.MultiSelectButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.multiselectbutton.InboxTabCoreTabtoolbarbuttonMultiselectbuttonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45561zO.A00;
                                            if (i2 != i || (bool = AbstractC45561zO.A01) == null) {
                                                if (AbstractC45561zO.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.inbox.tab.core.tabtoolbarbutton.multiselectbutton.InboxTabCoreTabtoolbarbuttonMultiselectbuttonKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45561zO.A01 = true;
                                                            AbstractC45561zO.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC45561zO.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P;
                                            C24750yX.A0G(this.A0K, 1);
                                            if (multiSelectBroadcastReceiver$BulkActionsConfig2 != null) {
                                                C271818c c271818c = new C271818c(67967);
                                                if (multiSelectBroadcastReceiver$BulkActionsConfig2.A06 || ((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                                    obj = C1Y5.A03;
                                                    this.A0E = obj;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, -1763805368);
                                                    }
                                                } else {
                                                    c271818c.get();
                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324140446274807L)) {
                                                        c271818c.get();
                                                        if (C18N.A1X(C1CO.A08(), 36324140445095149L)) {
                                                            c271818c.get();
                                                            if (!C18N.A1X(C1CO.A08(), 36324140446012659L)) {
                                                                B0O b0o = new B0O();
                                                                b0o.A01(EnumC81693qi.A1F, "type");
                                                                GS7.A01(b0o);
                                                                obj = C1Y5.A02;
                                                            }
                                                            this.A0E = obj;
                                                            j = c1ye.A00;
                                                            if (Systrace.A0F(j)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A0E = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0E != C1Y5.A03;
                        }

                        private boolean A0E() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            if (this.A0F == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.nativepagereply.adscreation.tabtoolbarbutton.adstoolbarbutton.AdsButtonTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.nativepagereply.plugins.adscreation.tabtoolbarbutton.TabToolbarButtonKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45731zh.A00;
                                            if (i2 != i || (bool = AbstractC45731zh.A01) == null) {
                                                if (AbstractC45731zh.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.nativepagereply.adscreation.tabtoolbarbutton.TabToolbarButtonKillSwitch");
                                                    try {
                                                        try {
                                                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                            C24750yX.A0C(contextA00);
                                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                            FbUserSession fbUserSession2 = C19p.A07;
                                                            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                                            C1tP c1tP = (C1tP) AbstractC272018e.A05(68082);
                                                            C24750yX.A0G(fbUserSessionA06, 0);
                                                            if (c1tP.A00(fbUserSessionA06)) {
                                                                AbstractC45731zh.A01 = Boolean.valueOf(z);
                                                                AbstractC45731zh.A00 = i;
                                                            } else {
                                                                boolean z = c1tP.A03(fbUserSessionA06, true);
                                                                AbstractC45731zh.A01 = Boolean.valueOf(z);
                                                                AbstractC45731zh.A00 = i;
                                                            }
                                                        } finally {
                                                            c1ye.A01();
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AbstractC45731zh.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            this.A02 = new AdsButtonTabButtonImplementation(this.A0K, this.A0I);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0F = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A0F = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0F != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0049, B:58:0x0053, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0F() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0G == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.nativepagereply.filters.tabtoolbarbutton.BusinessInboxFiltersTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36681iA.A00 != i || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0K;
                                            Context context2 = this.A0I;
                                            if (!C18P.A0S(fbUserSession2).A01(fbUserSession2)) {
                                                this.A03 = A01(context2, this.A0J, fbUserSession2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0G = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0G = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0G != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:84:0x0079 A[Catch: Exception -> 0x00aa, all -> 0x00b0, TRY_ENTER, TryCatch #2 {Exception -> 0x00aa, blocks: (B:63:0x0013, B:65:0x001b, B:79:0x0050, B:85:0x007c, B:87:0x008d, B:89:0x0096, B:90:0x00a0, B:95:0x00a9, B:84:0x0079, B:66:0x0020, B:68:0x0026, B:70:0x002a, B:71:0x002f, B:77:0x0048, B:74:0x0035, B:76:0x0045, B:94:0x00a6), top: B:109:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0G() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            if (this.A0H == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.publicchats.inboxtoolbar.biimchannelcreationtabbutton.BiimChannelCreationTabButtonImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0L.BZU("com.facebook.messaging.publicchats.plugins.inboxtoolbar.PublicchatsInboxtoolbarKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AbstractC45741zi.A00;
                                            if (i2 != i || (bool = AbstractC45741zi.A01) == null) {
                                                if (AbstractC45741zi.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.publicchats.inboxtoolbar.PublicchatsInboxtoolbarKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC45741zi.A01 = true;
                                                            AbstractC45741zi.A00 = i;
                                                            c1ye.A01();
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } catch (Throwable th) {
                                                        c1ye.A01();
                                                        throw th;
                                                    }
                                                }
                                                zBooleanValue = AbstractC45741zi.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            FbUserSession fbUserSession2 = this.A0K;
                                            Context context2 = this.A0I;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C271918d c271918d = new C271918d(99214);
                                            if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                                try {
                                                    if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990782380843L)) {
                                                        c271918d.get();
                                                        if (GJT.A00(fbUserSession2)) {
                                                            obj = C1Y5.A03;
                                                        } else {
                                                            this.A04 = A02(context2, fbUserSession2, this.A0M);
                                                            obj = C1Y5.A02;
                                                        }
                                                        this.A0H = obj;
                                                        long j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                            C0CT.A00(j, -1763805368);
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A0H = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th3) {
                                    C18P.A17(c1ye);
                                    throw th3;
                                }
                            }
                            return this.A0H != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:149:0x005b A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:154:0x0090 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:156:0x0096 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:165:0x0102 A[Catch: Exception -> 0x03bc, all -> 0x03be, TRY_LEAVE, TryCatch #0 {Exception -> 0x03bc, blocks: (B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:269:0x0028, outer: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:169:0x0113 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:171:0x0119 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:178:0x014b A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:183:0x0180 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:185:0x0186 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:190:0x01bb A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:192:0x01c1 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:197:0x01f6 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:199:0x01fc A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:204:0x0231 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:206:0x0237 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:211:0x026c A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:213:0x0272 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:218:0x02a7 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:220:0x02ad A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:233:0x0323 A[Catch: all -> 0x03d8, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:235:0x0329 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:247:0x0380 A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        /* JADX WARN: Removed duplicated region for block: B:263:0x03d0 A[Catch: all -> 0x03d8, LOOP:0: B:261:0x03c6->B:263:0x03d0, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x03d8, blocks: (B:140:0x0011, B:142:0x0020, B:146:0x0052, B:258:0x03bf, B:259:0x03c2, B:147:0x0055, B:149:0x005b, B:153:0x008d, B:154:0x0090, B:156:0x0096, B:166:0x0105, B:168:0x010d, B:169:0x0113, B:171:0x0119, B:173:0x0137, B:175:0x013f, B:176:0x0145, B:178:0x014b, B:182:0x017d, B:183:0x0180, B:185:0x0186, B:189:0x01b8, B:190:0x01bb, B:192:0x01c1, B:196:0x01f3, B:197:0x01f6, B:199:0x01fc, B:203:0x022e, B:204:0x0231, B:206:0x0237, B:210:0x0269, B:211:0x026c, B:213:0x0272, B:217:0x02a4, B:218:0x02a7, B:220:0x02ad, B:232:0x0320, B:233:0x0323, B:235:0x0329, B:244:0x0377, B:245:0x037a, B:247:0x0380, B:260:0x03c3, B:261:0x03c6, B:263:0x03d0, B:143:0x0028, B:145:0x003a, B:243:0x0373, B:253:0x03b7, B:254:0x03bb, B:256:0x03bd, B:150:0x0063, B:152:0x0075, B:157:0x009e, B:159:0x00ca, B:161:0x00de, B:162:0x00e0, B:164:0x00eb, B:165:0x0102, B:172:0x0121, B:179:0x0153, B:181:0x0165, B:186:0x018e, B:188:0x01a0, B:193:0x01c9, B:195:0x01db, B:200:0x0204, B:202:0x0216, B:207:0x023f, B:209:0x0251, B:214:0x027a, B:216:0x028c, B:221:0x02b5, B:223:0x02c5, B:225:0x02df, B:226:0x02e8, B:228:0x0300, B:230:0x0306, B:231:0x0311, B:252:0x03b4, B:236:0x0331, B:238:0x0344, B:239:0x0348, B:241:0x0355, B:242:0x036f, B:248:0x0388, B:250:0x0397, B:251:0x03b0), top: B:270:0x0011, inners: #2 }] */
                        @Override // p000X.InterfaceC89354Es
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public List BHh() {
                            EnumC34131dQ enumC34131dQ;
                            EnumC44601xd enumC44601xd;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0O;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "getTabToolbarButtonModel");
                            try {
                                ArrayList arrayList = new ArrayList(A00());
                                try {
                                    if (A04()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.aihomebutton.aihometoolbarbutton.AiHomeButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                        try {
                                            Context context2 = this.A0I;
                                            FbUserSession fbUserSession2 = this.A0K;
                                            C24750yX.A0I(context2, fbUserSession2);
                                            String string = context2.getString(2132018523);
                                            String str2 = "contentDescription";
                                            if (string != null) {
                                                arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context2, fbUserSession2, EnumC34131dQ.A2D), null, null, null, string, "AiHomeButton"));
                                                C18P.A18(c1ye);
                                                if (!A0D()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.multiselectbutton.multiselecttoolbarbutton.MultiSelectButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                    Context context3 = this.A0I;
                                                    FbUserSession fbUserSession3 = this.A0K;
                                                    C24750yX.A0I(context3, fbUserSession3);
                                                    string = context3.getString(2132028771);
                                                    str2 = "contentDescription";
                                                    if (string != null) {
                                                        arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context3, fbUserSession3, EnumC34131dQ.A2o), null, null, null, string, "MultiSelectButton"));
                                                        C18P.A18(c1ye);
                                                        if (A0B()) {
                                                            if (A0C()) {
                                                            }
                                                            if (!A06()) {
                                                            }
                                                        } else {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.composerbutton.composertoolbarbutton.ComposeButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                            Context context4 = this.A0I;
                                                            FbUserSession fbUserSession4 = this.A0K;
                                                            C24750yX.A0G(context4, 0);
                                                            C24750yX.A0G(fbUserSession4, 1);
                                                            C271918d c271918d = new C271918d(68418);
                                                            if (((MobileConfigUnsafeContext) ((C36251hR) C272118f.A01(98436)).A00).Ac4(36322959329218092L)) {
                                                                c271918d.get();
                                                                EnumC34131dQ enumC34131dQ2 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576557143604L) ? EnumC34131dQ.A5n : EnumC34131dQ.A2B;
                                                                string = context4.getString(2132020566);
                                                                str2 = "contentDescription";
                                                                if (string != null) {
                                                                    arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context4, fbUserSession4, enumC34131dQ2), null, null, null, string, "ComposerButton"));
                                                                    long j = c1ye.A00;
                                                                    if (Systrace.A0F(j)) {
                                                                        C0CT.A00(j, 820237276);
                                                                    }
                                                                    if (A0C()) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton.FacebookButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                        FacebookButtonTabButtonImplementation facebookButtonTabButtonImplementation = this.A01;
                                                                        arrayList.add(facebookButtonTabButtonImplementation.A01.A01((C42301tT) AbstractC29061Hl.A06(facebookButtonTabButtonImplementation.A00, 68111)));
                                                                        long j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    }
                                                                    if (!A06()) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkdeletethreadsbutton.bulkdeletethreadstoolbarbutton.BulkDeleteThreadsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                        Context context5 = this.A0I;
                                                                        FbUserSession fbUserSession5 = this.A0K;
                                                                        C24750yX.A0I(context5, fbUserSession5);
                                                                        string = context5.getString(2132019504);
                                                                        str2 = "contentDescription";
                                                                        if (string != null) {
                                                                            arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context5, fbUserSession5, EnumC34131dQ.A7h), null, null, null, string, "BulkDeleteThreadsButton"));
                                                                            C18P.A18(c1ye);
                                                                            if (!A05()) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkarchivethreadsbutton.bulkarchivethreadstoolbarbutton.BulkArchiveThreadsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                Context context6 = this.A0I;
                                                                                FbUserSession fbUserSession6 = this.A0K;
                                                                                C24750yX.A0I(context6, fbUserSession6);
                                                                                string = context6.getString(2132019491);
                                                                                str2 = "contentDescription";
                                                                                if (string != null) {
                                                                                    arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context6, fbUserSession6, EnumC34131dQ.A1G), null, null, null, string, "BulkArchiveThreadsButton"));
                                                                                    C18P.A18(c1ye);
                                                                                    if (!A07()) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkhidethreadsbutton.bulkhidethreadstoolbarbutton.BulkHideThreadsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                        Context context7 = this.A0I;
                                                                                        FbUserSession fbUserSession7 = this.A0K;
                                                                                        C24750yX.A0I(context7, fbUserSession7);
                                                                                        string = context7.getString(2132019506);
                                                                                        str2 = "contentDescription";
                                                                                        if (string != null) {
                                                                                            arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context7, fbUserSession7, EnumC34131dQ.A31), null, null, null, string, "BulkHideThreadsButton"));
                                                                                            C18P.A18(c1ye);
                                                                                            if (!A08()) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkleavethreadsbutton.bulkleavethreadstoolbarbutton.BulkLeaveThreadsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                                Context context8 = this.A0I;
                                                                                                FbUserSession fbUserSession8 = this.A0K;
                                                                                                C24750yX.A0I(context8, fbUserSession8);
                                                                                                string = context8.getString(2132019507);
                                                                                                str2 = "contentDescription";
                                                                                                if (string != null) {
                                                                                                    arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context8, fbUserSession8, EnumC34131dQ.A4e), null, null, null, string, "BulkLeaveThreadsButton"));
                                                                                                    C18P.A18(c1ye);
                                                                                                    if (!A09()) {
                                                                                                        atomicInteger.getAndIncrement();
                                                                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkreadthreadsbutton.bulkreadthreadstoolbarbutton.BulkReadThreadsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                                        Context context9 = this.A0I;
                                                                                                        FbUserSession fbUserSession9 = this.A0K;
                                                                                                        C24750yX.A0I(context9, fbUserSession9);
                                                                                                        string = context9.getString(2132019508);
                                                                                                        str2 = "contentDescription";
                                                                                                        if (string != null) {
                                                                                                            arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context9, fbUserSession9, EnumC34131dQ.A2v), null, null, null, string, "BulkReadThreadsButton"));
                                                                                                            C18P.A18(c1ye);
                                                                                                            if (!A0A()) {
                                                                                                                atomicInteger.getAndIncrement();
                                                                                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkunreadthreadsbutton.bulkunreadthreadstoolbarbutton.BulkUnreadThreadsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                                                Context context10 = this.A0I;
                                                                                                                FbUserSession fbUserSession10 = this.A0K;
                                                                                                                C24750yX.A0I(context10, fbUserSession10);
                                                                                                                string = context10.getString(2132019509);
                                                                                                                str2 = "contentDescription";
                                                                                                                if (string != null) {
                                                                                                                    arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context10, fbUserSession10, EnumC34131dQ.A2u), null, null, null, string, "BulkUnreadThreadsButton"));
                                                                                                                    C18P.A18(c1ye);
                                                                                                                    if (A0E()) {
                                                                                                                        if (A0F()) {
                                                                                                                        }
                                                                                                                        if (A0G()) {
                                                                                                                        }
                                                                                                                        while (arrayList.size() < A00()) {
                                                                                                                        }
                                                                                                                        return arrayList;
                                                                                                                    }
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.nativepagereply.adscreation.tabtoolbarbutton.adstoolbarbutton.AdsButtonTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                                                    AdsButtonTabButtonImplementation adsButtonTabButtonImplementation = this.A02;
                                                                                                                    Context context11 = adsButtonTabButtonImplementation.A01;
                                                                                                                    String string2 = context11.getString(2132025989);
                                                                                                                    if (string2 != null) {
                                                                                                                        FbUserSession fbUserSession11 = adsButtonTabButtonImplementation.A02;
                                                                                                                        C45901zy c45901zyA00 = AbstractC45751zj.A00(context11, fbUserSession11, EnumC34131dQ.A4x);
                                                                                                                        C57162hE c57162hE = adsButtonTabButtonImplementation.A0B;
                                                                                                                        C46221Lu6 c46221Lu6 = ((C1tP) C273418w.A0D(adsButtonTabButtonImplementation.A03)).A01(fbUserSession11) ? (C46221Lu6) C272118f.A01(131458) : null;
                                                                                                                        C273418w.A0G(adsButtonTabButtonImplementation.A05);
                                                                                                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_imp_persistent_entry_point");
                                                                                                                        if (C1CL.A02(fbUserSession11).mIsPageContext && c62112rgA0A.isSampled()) {
                                                                                                                            C62112rg.A05(c62112rgA0A, fbUserSession11);
                                                                                                                            c62112rgA0A.A6Z("extra_data", null);
                                                                                                                            c62112rgA0A.Beo();
                                                                                                                        }
                                                                                                                        arrayList.add(new C45911zz(null, c57162hE, c45901zyA00, null, c46221Lu6, null, string2, "AdsCreation"));
                                                                                                                        C18P.A18(c1ye);
                                                                                                                        if (A0F()) {
                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                            c1ye.A04("messaging.nativepagereply.filters.tabtoolbarbutton.BusinessInboxFiltersTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                                                            BusinessInboxFiltersTabButtonImplementation businessInboxFiltersTabButtonImplementation = this.A03;
                                                                                                                            if (((C35331fn) AbstractC29061Hl.A06(businessInboxFiltersTabButtonImplementation.A02, 69567)).A01()) {
                                                                                                                                enumC34131dQ = EnumC34131dQ.A3O;
                                                                                                                                enumC44601xd = EnumC44601xd.A06;
                                                                                                                            } else {
                                                                                                                                enumC34131dQ = EnumC34131dQ.A1y;
                                                                                                                                enumC44601xd = null;
                                                                                                                            }
                                                                                                                            Context context12 = businessInboxFiltersTabButtonImplementation.A00;
                                                                                                                            string = context12.getString(2132019157);
                                                                                                                            str2 = "contentDescription";
                                                                                                                            if (string != null) {
                                                                                                                                arrayList.add(new C45911zz(null, businessInboxFiltersTabButtonImplementation.A06, AbstractC45751zj.A00(context12, businessInboxFiltersTabButtonImplementation.A02, enumC34131dQ), enumC44601xd, null, null, string, "BusinessInboxFiltersButton"));
                                                                                                                                C18P.A18(c1ye);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (A0G()) {
                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                            c1ye.A04("messaging.publicchats.inboxtoolbar.biimchannelcreationtabbutton.BiimChannelCreationTabButtonImplementation", "getTabToolbarButtonModel");
                                                                                                                            BiimChannelCreationTabButtonImplementation biimChannelCreationTabButtonImplementation = this.A04;
                                                                                                                            Context context13 = biimChannelCreationTabButtonImplementation.A00;
                                                                                                                            String string3 = context13.getString(2132019138);
                                                                                                                            if (string3 != null) {
                                                                                                                                arrayList.add(new C45911zz(null, null, AbstractC45751zj.A00(context13, biimChannelCreationTabButtonImplementation.A01, EnumC34131dQ.A1J), null, null, null, string3, "BusinessInboxChannelCreationButton"));
                                                                                                                            } else {
                                                                                                                                C2N6.A07(string3, "contentDescription");
                                                                                                                            }
                                                                                                                        }
                                                                                                                        while (arrayList.size() < A00()) {
                                                                                                                            arrayList.add(null);
                                                                                                                        }
                                                                                                                        return arrayList;
                                                                                                                    }
                                                                                                                    C2N6.A07(string2, "contentDescription");
                                                                                                                }
                                                                                                            } else if (A0E()) {
                                                                                                            }
                                                                                                        }
                                                                                                    } else if (!A0A()) {
                                                                                                    }
                                                                                                }
                                                                                            } else if (!A09()) {
                                                                                            }
                                                                                        }
                                                                                    } else if (!A08()) {
                                                                                    }
                                                                                }
                                                                            } else if (!A07()) {
                                                                            }
                                                                        }
                                                                    } else if (!A05()) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (A0B()) {
                                                }
                                            }
                                            C2N6.A07(string, str2);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } else if (!A0D()) {
                                    }
                                    throw C0RU.createAndThrow();
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            long j;
                            boolean zA0F;
                            String str4;
                            Context context2;
                            boolean z;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0O;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onClick");
                            try {
                                try {
                                    try {
                                        if (!str2.equals("AiHomeButton") || !A04()) {
                                            try {
                                                try {
                                                    if (str2.equals("MultiSelectButton") && A0D()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.multiselectbutton.multiselecttoolbarbutton.MultiSelectButtonTabButtonImplementation", "onClick");
                                                        final Context context3 = this.A0I;
                                                        final FbUserSession fbUserSession2 = this.A0K;
                                                        C24750yX.A0I(view, context3);
                                                        C24750yX.A0G(fbUserSession2, 2);
                                                        EOX eoxA01 = ((GQ3) AbstractC272018e.A05(68400)).A01(view, (MigColorScheme) AbstractC272018e.A08(context3, null, 66203));
                                                        B0O b0o = new B0O();
                                                        b0o.A01(EnumC81693qi.A1F, "type");
                                                        GS7.A02(b0o);
                                                        final int i2 = 0;
                                                        eoxA01.A04.add(2132028771).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(fbUserSession2, context3, i2) { // from class: X.3N4

                                                            /* renamed from: $t */
                                                            public final int f296$t;
                                                            public final Object A00;
                                                            public final Object A01;

                                                            {
                                                                this.f296$t = i2;
                                                                this.A00 = context3;
                                                                this.A01 = fbUserSession2;
                                                            }

                                                            @Override // android.view.MenuItem.OnMenuItemClickListener
                                                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                                                AdsButtonTabButtonImplementation adsButtonTabButtonImplementation;
                                                                FbUserSession fbUserSession3;
                                                                EnumC25889CIj enumC25889CIj;
                                                                C62112rg c62112rgA0A;
                                                                int i3;
                                                                switch (this.f296$t) {
                                                                    case 0:
                                                                        AbstractC35411fv.A03((Context) this.A00, true);
                                                                        B0O b0o2 = new B0O();
                                                                        b0o2.A01(EnumC81693qi.A1e, "type");
                                                                        GS7.A02(b0o2);
                                                                        return true;
                                                                    case 1:
                                                                        adsButtonTabButtonImplementation = (AdsButtonTabButtonImplementation) this.A01;
                                                                        C273418w.A0G(adsButtonTabButtonImplementation.A05);
                                                                        fbUserSession3 = (FbUserSession) this.A00;
                                                                        enumC25889CIj = EnumC25889CIj.A02;
                                                                        break;
                                                                    default:
                                                                        adsButtonTabButtonImplementation = (AdsButtonTabButtonImplementation) this.A01;
                                                                        C273418w.A0G(adsButtonTabButtonImplementation.A05);
                                                                        fbUserSession3 = (FbUserSession) this.A00;
                                                                        enumC25889CIj = EnumC25889CIj.A03;
                                                                        break;
                                                                }
                                                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                                                linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, CLQ.A09.serverValue);
                                                                if (enumC25889CIj != EnumC25889CIj.A02) {
                                                                    if (enumC25889CIj == EnumC25889CIj.A03) {
                                                                        c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_submenu_manage_ad");
                                                                        i3 = 13;
                                                                    }
                                                                    return AdsButtonTabButtonImplementation.A00(enumC25889CIj, adsButtonTabButtonImplementation);
                                                                }
                                                                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_submenu_create_ad");
                                                                i3 = 12;
                                                                C56332fO c56332fO = new C56332fO(c62112rgA0A, i3);
                                                                if (C1CL.A02(fbUserSession3).mIsPageContext && C0JZ.A00(c56332fO)) {
                                                                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession3;
                                                                    c56332fO.A0B("page_id", C18O.A0c(fbUserSessionImpl.A00));
                                                                    c56332fO.A0B("admin_id", C18O.A0c(fbUserSessionImpl.A01));
                                                                    c56332fO.A0G(linkedHashMapA10);
                                                                    c56332fO.Beo();
                                                                }
                                                                return AdsButtonTabButtonImplementation.A00(enumC25889CIj, adsButtonTabButtonImplementation);
                                                            }
                                                        });
                                                        eoxA01.A01();
                                                    } else if (str2.equals("ComposerButton") && A0B()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.composerbutton.composertoolbarbutton.ComposeButtonTabButtonImplementation", "onClick");
                                                        InterfaceC883249o interfaceC883249o2 = this.A0N;
                                                        FbUserSession fbUserSession3 = this.A0K;
                                                        Context context4 = this.A0I;
                                                        C24750yX.A0G(fbUserSession3, 1);
                                                        C24750yX.A0G(context4, 2);
                                                        C25V c25v = (C25V) C272118f.A01(68120);
                                                        D8Q d8q = (D8Q) C272118f.A01(82842);
                                                        if (interfaceC883249o2 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        c25v.A02.A04(fbUserSession3, "topRightOmnipicker");
                                                        interfaceC883249o2.CfT(context4, ImmutableList.m410of());
                                                        C24750yX.A0G(C0RG.A00, 1);
                                                        if (C18N.A1X(C273418w.A09(d8q.A01), 36316211935455940L)) {
                                                            if (d8q.A00 != 0) {
                                                                D8Q.A01(d8q, new C22410AlA(CancelReason.SYSTEM_CANCELLED, d8q, 8));
                                                            }
                                                            d8q.A00 = D8Q.A00(d8q).generateNewFlowId(460133264);
                                                            D8Q.A00(d8q).flowStartIfNotOngoing(d8q.A00, new UserFlowConfig(C24750yX.A04("INBOX_COMPOSER_NEW_CHAT"), false));
                                                        }
                                                        if (EndToEnd.A05()) {
                                                            C0M4 c0m4 = c25v.A01.A00;
                                                            C18N.A0W(c0m4).markerStart(60500606);
                                                            C18N.A0W(c0m4).markerEnd(60500606, (short) 2);
                                                        }
                                                        C273418w c273418wA00 = C273318u.A00(98344);
                                                        C273418w c273418wA002 = C273318u.A00(99214);
                                                        if (C273418w.A0K(c273418wA00)) {
                                                            C273418w.A0G(c273418wA002);
                                                            if (GJT.A00(fbUserSession3)) {
                                                                C134926Uo.A00(EnumC198479Ze.A04, FNf.TAP, (C134926Uo) C272118f.A01(68487), null, "", "INBOX", null, null);
                                                            }
                                                        }
                                                    } else if (str2.equals("FacebookButton") && A0C()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton.FacebookButtonTabButtonImplementation", "onClick");
                                                        FacebookButtonTabButtonImplementation facebookButtonTabButtonImplementation = this.A01;
                                                        C24750yX.A0G(str3, 1);
                                                        FbUserSession fbUserSession4 = facebookButtonTabButtonImplementation.A00;
                                                        C42301tT c42301tT = (C42301tT) AbstractC29061Hl.A06(fbUserSession4, 68111);
                                                        long j2 = i;
                                                        long j3 = ((C4C0) c42301tT).A00.A00;
                                                        C273418w.A0G(facebookButtonTabButtonImplementation.A04);
                                                        boolean zA1X = C18N.A1X(C1CO.A03(), 72341229383588507L);
                                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_trep_click");
                                                        if (c62112rgA0A.isSampled()) {
                                                            C30E c30e = new C30E();
                                                            c30e.A01(C2KN.A0C, "major_surface");
                                                            c30e.A01(C2KO.A0i, "minor_surface");
                                                            c30e.A01(null, "entry_point");
                                                            C30H c30h = new C30H();
                                                            c30h.A06("absolute_position", Long.valueOf(j2));
                                                            C30F c30f = new C30F();
                                                            c30f.A06("count", Long.valueOf(j3));
                                                            C30G c30g = new C30G();
                                                            c30g.A01(C2KS.A06, "type");
                                                            c30g.A02(c30h, "ranking");
                                                            c30g.A02(c30f, "badging");
                                                            C39I c39i = zA1X ? C39I.A02 : C39I.A01;
                                                            C30C c30c = new C30C();
                                                            C30D c30d = new C30D();
                                                            c30d.A07("id", str3);
                                                            c30c.A02(c30d, "session");
                                                            c30c.A01(c39i, "destination_surface");
                                                            c62112rgA0A.A0C();
                                                            c62112rgA0A.A7h(c30e, "surface");
                                                            c62112rgA0A.A7h(c30c, "action_context");
                                                            c62112rgA0A.A7h(c30g, "target");
                                                            c62112rgA0A.Beo();
                                                        }
                                                        C273418w.A0C(((C62162rm) C273418w.A0D(facebookButtonTabButtonImplementation.A05)).A00).markerStartWithCancelPolicy(263198927, false);
                                                        C45641zY c45641zY = facebookButtonTabButtonImplementation.A01;
                                                        C273418w.A0G(facebookButtonTabButtonImplementation.A06);
                                                        C45641zY.A00(C2GJ.INBOX_CHATS, fbUserSession4, c45641zY, c42301tT);
                                                    } else if (str2.equals("BulkDeleteThreadsButton") && A06()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkdeletethreadsbutton.bulkdeletethreadstoolbarbutton.BulkDeleteThreadsButtonTabButtonImplementation", "onClick");
                                                        Context context5 = this.A0I;
                                                        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = this.A0P;
                                                        C18P.A1J(context5, this.A0K);
                                                        if (multiSelectBroadcastReceiver$BulkActionsConfig2 == null || multiSelectBroadcastReceiver$BulkActionsConfig2.A00 != 0) {
                                                            A03(context5, EnumC680638i.DELETE);
                                                        }
                                                    } else {
                                                        if (str2.equals("BulkArchiveThreadsButton") && A05()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkarchivethreadsbutton.bulkarchivethreadstoolbarbutton.BulkArchiveThreadsButtonTabButtonImplementation", "onClick");
                                                            context2 = this.A0I;
                                                            C18P.A1I(context2, this.A0K);
                                                            A03(context2, EnumC680638i.ARCHIVE);
                                                        } else if (str2.equals("BulkHideThreadsButton") && A07()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkhidethreadsbutton.bulkhidethreadstoolbarbutton.BulkHideThreadsButtonTabButtonImplementation", "onClick");
                                                            context2 = this.A0I;
                                                            C18P.A1I(context2, this.A0K);
                                                            A03(context2, EnumC680638i.HIDE);
                                                        } else if (str2.equals("BulkLeaveThreadsButton") && A08()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkleavethreadsbutton.bulkleavethreadstoolbarbutton.BulkLeaveThreadsButtonTabButtonImplementation", "onClick");
                                                            Context context6 = this.A0I;
                                                            C18P.A1I(context6, this.A0K);
                                                            A03(context6, EnumC680638i.LEAVE);
                                                        } else if (str2.equals("BulkReadThreadsButton") && A09()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkreadthreadsbutton.bulkreadthreadstoolbarbutton.BulkReadThreadsButtonTabButtonImplementation", "onClick");
                                                            Context context7 = this.A0I;
                                                            MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig3 = this.A0P;
                                                            C18P.A1J(context7, this.A0K);
                                                            if (multiSelectBroadcastReceiver$BulkActionsConfig3 == null || (multiSelectBroadcastReceiver$BulkActionsConfig3.A00 != 0 && multiSelectBroadcastReceiver$BulkActionsConfig3.A05)) {
                                                                A03(context7, EnumC680638i.READ);
                                                                AbstractC35411fv.A03(context7, false);
                                                            }
                                                        } else if (str2.equals("BulkUnreadThreadsButton") && A0A()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkunreadthreadsbutton.bulkunreadthreadstoolbarbutton.BulkUnreadThreadsButtonTabButtonImplementation", "onClick");
                                                            FbUserSession fbUserSession5 = this.A0K;
                                                            context2 = this.A0I;
                                                            z = false;
                                                            C24750yX.A0H(fbUserSession5, 0, context2);
                                                            A03(context2, EnumC680638i.UNREAD);
                                                            AbstractC35411fv.A03(context2, z);
                                                        } else if (str2.equals("AdsCreation") && A0E()) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.nativepagereply.adscreation.tabtoolbarbutton.adstoolbarbutton.AdsButtonTabButtonImplementation", "onClick");
                                                            final AdsButtonTabButtonImplementation adsButtonTabButtonImplementation = this.A02;
                                                            C24750yX.A0G(view, 0);
                                                            C0M4 c0m42 = adsButtonTabButtonImplementation.A03.A00;
                                                            C1tP c1tP = (C1tP) c0m42.get();
                                                            final FbUserSession fbUserSession6 = adsButtonTabButtonImplementation.A02;
                                                            if (c1tP.A00(fbUserSession6)) {
                                                                String strA03 = ((C48707NLu) C273418w.A0D(adsButtonTabButtonImplementation.A04)).A03(adsButtonTabButtonImplementation.A01, CLQ.A09);
                                                                C273418w.A0G(adsButtonTabButtonImplementation.A05);
                                                                C3LC.A00(fbUserSession6, strA03);
                                                            } else if (((C1tP) c0m42.get()).A03(fbUserSession6, false)) {
                                                                if (C18N.A1X(C1CO.A09(c0m42), 36320055931387846L) && C18N.A1X(C1CO.A09(c0m42), 36320055931322309L)) {
                                                                    GQ3 gq3 = (GQ3) AbstractC272018e.A05(68400);
                                                                    MigColorScheme migColorScheme2 = adsButtonTabButtonImplementation.A0C;
                                                                    EOX eoxA012 = gq3.A01(view, migColorScheme2);
                                                                    K2O k2o = eoxA012.A04;
                                                                    MenuItem menuItemAdd = k2o.add(2132025977);
                                                                    C0M4 c0m43 = adsButtonTabButtonImplementation.A08.A00;
                                                                    menuItemAdd.setIcon(((C45761zk) c0m43.get()).A0A(EnumC34131dQ.A5n, migColorScheme2.B7P()));
                                                                    final int i3 = 1;
                                                                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(adsButtonTabButtonImplementation, fbUserSession6, i3) { // from class: X.3N4

                                                                        /* renamed from: $t */
                                                                        public final int f296$t;
                                                                        public final Object A00;
                                                                        public final Object A01;

                                                                        {
                                                                            this.f296$t = i3;
                                                                            this.A00 = fbUserSession6;
                                                                            this.A01 = adsButtonTabButtonImplementation;
                                                                        }

                                                                        @Override // android.view.MenuItem.OnMenuItemClickListener
                                                                        public final boolean onMenuItemClick(MenuItem menuItem) {
                                                                            AdsButtonTabButtonImplementation adsButtonTabButtonImplementation2;
                                                                            FbUserSession fbUserSession32;
                                                                            EnumC25889CIj enumC25889CIj;
                                                                            C62112rg c62112rgA0A2;
                                                                            int i32;
                                                                            switch (this.f296$t) {
                                                                                case 0:
                                                                                    AbstractC35411fv.A03((Context) this.A00, true);
                                                                                    B0O b0o2 = new B0O();
                                                                                    b0o2.A01(EnumC81693qi.A1e, "type");
                                                                                    GS7.A02(b0o2);
                                                                                    return true;
                                                                                case 1:
                                                                                    adsButtonTabButtonImplementation2 = (AdsButtonTabButtonImplementation) this.A01;
                                                                                    C273418w.A0G(adsButtonTabButtonImplementation2.A05);
                                                                                    fbUserSession32 = (FbUserSession) this.A00;
                                                                                    enumC25889CIj = EnumC25889CIj.A02;
                                                                                    break;
                                                                                default:
                                                                                    adsButtonTabButtonImplementation2 = (AdsButtonTabButtonImplementation) this.A01;
                                                                                    C273418w.A0G(adsButtonTabButtonImplementation2.A05);
                                                                                    fbUserSession32 = (FbUserSession) this.A00;
                                                                                    enumC25889CIj = EnumC25889CIj.A03;
                                                                                    break;
                                                                            }
                                                                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                                                                            linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, CLQ.A09.serverValue);
                                                                            if (enumC25889CIj != EnumC25889CIj.A02) {
                                                                                if (enumC25889CIj == EnumC25889CIj.A03) {
                                                                                    c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_submenu_manage_ad");
                                                                                    i32 = 13;
                                                                                }
                                                                                return AdsButtonTabButtonImplementation.A00(enumC25889CIj, adsButtonTabButtonImplementation2);
                                                                            }
                                                                            c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_submenu_create_ad");
                                                                            i32 = 12;
                                                                            C56332fO c56332fO = new C56332fO(c62112rgA0A2, i32);
                                                                            if (C1CL.A02(fbUserSession32).mIsPageContext && C0JZ.A00(c56332fO)) {
                                                                                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession32;
                                                                                c56332fO.A0B("page_id", C18O.A0c(fbUserSessionImpl.A00));
                                                                                c56332fO.A0B("admin_id", C18O.A0c(fbUserSessionImpl.A01));
                                                                                c56332fO.A0G(linkedHashMapA10);
                                                                                c56332fO.Beo();
                                                                            }
                                                                            return AdsButtonTabButtonImplementation.A00(enumC25889CIj, adsButtonTabButtonImplementation2);
                                                                        }
                                                                    });
                                                                    MenuItem menuItemAdd2 = k2o.add(2132025988);
                                                                    menuItemAdd2.setIcon(((C45761zk) c0m43.get()).A0A(EnumC34131dQ.A7i, migColorScheme2.B7P()));
                                                                    final int i4 = 2;
                                                                    menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(adsButtonTabButtonImplementation, fbUserSession6, i4) { // from class: X.3N4

                                                                        /* renamed from: $t */
                                                                        public final int f296$t;
                                                                        public final Object A00;
                                                                        public final Object A01;

                                                                        {
                                                                            this.f296$t = i4;
                                                                            this.A00 = fbUserSession6;
                                                                            this.A01 = adsButtonTabButtonImplementation;
                                                                        }

                                                                        @Override // android.view.MenuItem.OnMenuItemClickListener
                                                                        public final boolean onMenuItemClick(MenuItem menuItem) {
                                                                            AdsButtonTabButtonImplementation adsButtonTabButtonImplementation2;
                                                                            FbUserSession fbUserSession32;
                                                                            EnumC25889CIj enumC25889CIj;
                                                                            C62112rg c62112rgA0A2;
                                                                            int i32;
                                                                            switch (this.f296$t) {
                                                                                case 0:
                                                                                    AbstractC35411fv.A03((Context) this.A00, true);
                                                                                    B0O b0o2 = new B0O();
                                                                                    b0o2.A01(EnumC81693qi.A1e, "type");
                                                                                    GS7.A02(b0o2);
                                                                                    return true;
                                                                                case 1:
                                                                                    adsButtonTabButtonImplementation2 = (AdsButtonTabButtonImplementation) this.A01;
                                                                                    C273418w.A0G(adsButtonTabButtonImplementation2.A05);
                                                                                    fbUserSession32 = (FbUserSession) this.A00;
                                                                                    enumC25889CIj = EnumC25889CIj.A02;
                                                                                    break;
                                                                                default:
                                                                                    adsButtonTabButtonImplementation2 = (AdsButtonTabButtonImplementation) this.A01;
                                                                                    C273418w.A0G(adsButtonTabButtonImplementation2.A05);
                                                                                    fbUserSession32 = (FbUserSession) this.A00;
                                                                                    enumC25889CIj = EnumC25889CIj.A03;
                                                                                    break;
                                                                            }
                                                                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                                                                            linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, CLQ.A09.serverValue);
                                                                            if (enumC25889CIj != EnumC25889CIj.A02) {
                                                                                if (enumC25889CIj == EnumC25889CIj.A03) {
                                                                                    c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_submenu_manage_ad");
                                                                                    i32 = 13;
                                                                                }
                                                                                return AdsButtonTabButtonImplementation.A00(enumC25889CIj, adsButtonTabButtonImplementation2);
                                                                            }
                                                                            c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_submenu_create_ad");
                                                                            i32 = 12;
                                                                            C56332fO c56332fO = new C56332fO(c62112rgA0A2, i32);
                                                                            if (C1CL.A02(fbUserSession32).mIsPageContext && C0JZ.A00(c56332fO)) {
                                                                                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession32;
                                                                                c56332fO.A0B("page_id", C18O.A0c(fbUserSessionImpl.A00));
                                                                                c56332fO.A0B("admin_id", C18O.A0c(fbUserSessionImpl.A01));
                                                                                c56332fO.A0G(linkedHashMapA10);
                                                                                c56332fO.Beo();
                                                                            }
                                                                            return AdsButtonTabButtonImplementation.A00(enumC25889CIj, adsButtonTabButtonImplementation2);
                                                                        }
                                                                    });
                                                                    eoxA012.A00();
                                                                    eoxA012.A01();
                                                                    str4 = "sub_menu";
                                                                } else {
                                                                    AdsButtonTabButtonImplementation.A00(EnumC25889CIj.A02, adsButtonTabButtonImplementation);
                                                                    str4 = "native_ad_creation";
                                                                }
                                                                C273418w.A0G(adsButtonTabButtonImplementation.A05);
                                                                C3LC.A00(fbUserSession6, str4);
                                                                if (((C1tP) c0m42.get()).A01(fbUserSession6)) {
                                                                    C18N.A1I(C273418w.A0A(adsButtonTabButtonImplementation.A07), C23A.A0o, false);
                                                                }
                                                            }
                                                        } else {
                                                            if (!str2.equals("BusinessInboxFiltersButton") || !A0F()) {
                                                                if (str2.equals("BusinessInboxChannelCreationButton") && A0G()) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.publicchats.inboxtoolbar.biimchannelcreationtabbutton.BiimChannelCreationTabButtonImplementation", "onClick");
                                                                    BiimChannelCreationTabButtonImplementation biimChannelCreationTabButtonImplementation = this.A04;
                                                                    InterfaceC875145m interfaceC875145m2 = biimChannelCreationTabButtonImplementation.A02;
                                                                    if (interfaceC875145m2 != null) {
                                                                        C26728Cib c26728Cib = (C26728Cib) C1Y5.A00("com_facebook_messaging_publicchats_plugins_interfaces_creation_navigation_DiscoverablePublicChatCreationNavigationInterfaceSpec", "All", new Object[]{biimChannelCreationTabButtonImplementation.A01, biimChannelCreationTabButtonImplementation.A00, interfaceC875145m2, true, CJW.A02});
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        if (interfaceC875145m2.Baj()) {
                                                                            C273418w.A0G(biimChannelCreationTabButtonImplementation.A03);
                                                                            C22369AkV.A02(CO7.A03, null, 145, 86, 19);
                                                                            AbstractC26478CeD.A00(c26728Cib);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.nativepagereply.filters.tabtoolbarbutton.BusinessInboxFiltersTabButtonImplementation", "onClick");
                                                            BusinessInboxFiltersTabButtonImplementation businessInboxFiltersTabButtonImplementation = this.A03;
                                                            BusinessInboxFiltersBottomSheetDialogFragment businessInboxFiltersBottomSheetDialogFragment = new BusinessInboxFiltersBottomSheetDialogFragment();
                                                            businessInboxFiltersBottomSheetDialogFragment.setArguments(C18N.A0G());
                                                            businessInboxFiltersBottomSheetDialogFragment.A0u(true);
                                                            AbstractC272018e.A05(69162);
                                                            FbUserSession fbUserSession7 = businessInboxFiltersTabButtonImplementation.A02;
                                                            String str5 = ((FbUserSessionImpl) fbUserSession7).A00;
                                                            C62112rg c62112rgA0A2 = C18O.A0A(C18P.A0J(fbUserSession7), "messenger_business_inbox_filter_toolbar_button_click");
                                                            if (c62112rgA0A2.isSampled()) {
                                                                C62112rg.A06(c62112rgA0A2, "business_inbox_filter");
                                                                C62112rg.A04(new C66562zk(), c62112rgA0A2, str5);
                                                            }
                                                            C0X0 c0x02 = businessInboxFiltersTabButtonImplementation.A01;
                                                            if (c0x02 == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            businessInboxFiltersBottomSheetDialogFragment.A0x(c0x02, "business_inbox_filters_bottom_sheet_tag");
                                                            C3HQ c3hq = (C3HQ) C273418w.A0D(businessInboxFiltersTabButtonImplementation.A05);
                                                            boolean zA01 = ((C35331fn) AbstractC29061Hl.A06(businessInboxFiltersTabButtonImplementation.A02, 69567)).A01();
                                                            C209569xr c209569xr = (C209569xr) C273418w.A0D(c3hq.A01);
                                                            C28051Cd c28051Cd = zA01 ? C23A.A09 : C23A.A0W;
                                                            C24750yX.A0F(c28051Cd);
                                                            c209569xr.A00(c28051Cd);
                                                        }
                                                        z = false;
                                                        AbstractC35411fv.A03(context2, z);
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                th = th;
                                                if (!zA0F) {
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.aihomebutton.aihometoolbarbutton.AiHomeButtonTabButtonImplementation", "onClick");
                                        FbUserSession fbUserSession8 = this.A0K;
                                        C0X0 c0x03 = this.A0J;
                                        InterfaceC875145m interfaceC875145m3 = this.A0M;
                                        Context context8 = this.A0I;
                                        C18O.A1L(fbUserSession8, 0, context8);
                                        if (c0x03 != null && interfaceC875145m3 != null) {
                                            D9J d9j = (D9J) AbstractC272018e.A05(82349);
                                            C2ON c2on = C2ON.A0v;
                                            d9j.A07(c2on);
                                            C22367AkT c22367AkTA0G = C18O.A0G();
                                            if (c22367AkTA0G != null) {
                                                c22367AkTA0G.A08(context8, c0x03, c2on, interfaceC875145m3, false, false);
                                            }
                                        }
                                        C18P.A18(c1ye);
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            I04 i04;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0O;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onInvisible");
                            try {
                                try {
                                    try {
                                        if (str2.equals("AdsCreation") && A0E()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.adscreation.tabtoolbarbutton.adstoolbarbutton.AdsButtonTabButtonImplementation", "onInvisible");
                                            i04 = this.A02.A00;
                                            if (i04 != null && i04.A0Y) {
                                                i04.A07();
                                            }
                                            C18P.A18(c1ye);
                                        } else if (str2.equals("BusinessInboxFiltersButton") && A0F()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.filters.tabtoolbarbutton.BusinessInboxFiltersTabButtonImplementation", "onInvisible");
                                            i04 = this.A03.A03;
                                            if (i04 != null && i04.A0Y) {
                                                i04.A07();
                                            }
                                            C18P.A18(c1ye);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            boolean z;
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0O;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onLongClick");
                            try {
                                if (str2.equals("AiHomeButton") && A04()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.aihomebutton.aihometoolbarbutton.AiHomeButtonTabButtonImplementation", "onLongClick");
                                    z = false;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } else if (str2.equals("MultiSelectButton") && A0D()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.multiselectbutton.multiselecttoolbarbutton.MultiSelectButtonTabButtonImplementation", "onLongClick");
                                    z = false;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } else {
                                    try {
                                        try {
                                            if (str2.equals("ComposerButton") && A0B()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.composerbutton.composertoolbarbutton.ComposeButtonTabButtonImplementation", "onLongClick");
                                                Context context2 = this.A0I;
                                                FbUserSession fbUserSession2 = this.A0K;
                                                C24750yX.A0I(context2, fbUserSession2);
                                                if (AnonymousClass001.A1U(C272118f.A01(98454))) {
                                                    ((NEV) C272118f.A01(131288)).A00(context2, fbUserSession2, ComposeButtonTabButtonImplementation.A00);
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else if (str2.equals("FacebookButton") && A0C()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton.FacebookButtonTabButtonImplementation", "onLongClick");
                                                FacebookButtonTabButtonImplementation facebookButtonTabButtonImplementation = this.A01;
                                                FbUserSession fbUserSession3 = facebookButtonTabButtonImplementation.A00;
                                                C42301tT c42301tT = (C42301tT) AbstractC29061Hl.A06(fbUserSession3, 68111);
                                                C45641zY c45641zY = facebookButtonTabButtonImplementation.A01;
                                                C273418w.A0G(facebookButtonTabButtonImplementation.A06);
                                                C2GJ c2gj = C2GJ.INBOX_CHATS;
                                                C24750yX.A0G(c42301tT, 1);
                                                C45641zY.A00(c2gj, fbUserSession3, c45641zY, c42301tT);
                                                z = true;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else if (str2.equals("BulkDeleteThreadsButton") && A06()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkdeletethreadsbutton.bulkdeletethreadstoolbarbutton.BulkDeleteThreadsButtonTabButtonImplementation", "onLongClick");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else if (str2.equals("BulkArchiveThreadsButton") && A05()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkarchivethreadsbutton.bulkarchivethreadstoolbarbutton.BulkArchiveThreadsButtonTabButtonImplementation", "onLongClick");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else if (str2.equals("BulkHideThreadsButton") && A07()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkhidethreadsbutton.bulkhidethreadstoolbarbutton.BulkHideThreadsButtonTabButtonImplementation", "onLongClick");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else if (str2.equals("BulkLeaveThreadsButton") && A08()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkleavethreadsbutton.bulkleavethreadstoolbarbutton.BulkLeaveThreadsButtonTabButtonImplementation", "onLongClick");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else if (str2.equals("BulkReadThreadsButton") && A09()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkreadthreadsbutton.bulkreadthreadstoolbarbutton.BulkReadThreadsButtonTabButtonImplementation", "onLongClick");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else {
                                                if (!str2.equals("BulkUnreadThreadsButton") || !A0A()) {
                                                    c1ye.A00();
                                                    return false;
                                                }
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.bulkunreadthreadsbutton.bulkunreadthreadstoolbarbutton.BulkUnreadThreadsButtonTabButtonImplementation", "onLongClick");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                return z;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            long j;
                            boolean zA0F;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0O;
                            c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onVisible");
                            try {
                                try {
                                    try {
                                        if (str2.equals("AiHomeButton") && A04()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.aihomebutton.aihometoolbarbutton.AiHomeButtonTabButtonImplementation", "onVisible");
                                            ((D9J) AbstractC272018e.A05(82349)).A08(C2ON.A0v);
                                        } else if (str2.equals("ComposerButton") && A0B()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.composerbutton.composertoolbarbutton.ComposeButtonTabButtonImplementation", "onVisible");
                                            if (((Boolean) new C271918d(98344).get()).booleanValue()) {
                                                C134926Uo.A00(EnumC198479Ze.A03, FNf.IMPRESSION, (C134926Uo) C272118f.A01(68487), null, "", "INBOX", null, null);
                                            }
                                        } else if (str2.equals("FacebookButton") && A0C()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.tab.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton.FacebookButtonTabButtonImplementation", "onVisible");
                                            try {
                                                try {
                                                    FacebookButtonTabButtonImplementation facebookButtonTabButtonImplementation = this.A01;
                                                    C24750yX.A0G(str3, 2);
                                                    C42301tT c42301tT = (C42301tT) AbstractC29061Hl.A06(facebookButtonTabButtonImplementation.A00, 68111);
                                                    facebookButtonTabButtonImplementation.A01.A02(C2GJ.INBOX_CHATS, c42301tT);
                                                    long j2 = i;
                                                    long j3 = ((C4C0) c42301tT).A00.A00;
                                                    C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_trep_impression");
                                                    if (c62112rgA00.isSampled()) {
                                                        C2KL c2kl = C2KL.ONE_PX_IMPRESSION;
                                                        C2KM c2km = new C2KM();
                                                        c2km.A01(C2KN.A0C, "major_surface");
                                                        c2km.A01(C2KO.A0i, "minor_surface");
                                                        c2km.A01(null, "entry_point");
                                                        C2KP c2kp = new C2KP();
                                                        c2kp.A06("absolute_position", Long.valueOf(j2));
                                                        C2KQ c2kq = new C2KQ();
                                                        c2kq.A06("count", Long.valueOf(j3));
                                                        C2KR c2kr = new C2KR();
                                                        c2kr.A01(C2KS.A06, "type");
                                                        c2kr.A02(c2kp, "ranking");
                                                        c2kr.A02(c2kq, "badging");
                                                        C2KT c2kt = new C2KT();
                                                        C2KU c2ku = new C2KU();
                                                        c2ku.A07("id", str3);
                                                        c2kt.A02(c2ku, "session");
                                                        c62112rgA00.A5q(c2kl, "event_type");
                                                        c62112rgA00.A7h(c2km, "surface");
                                                        c62112rgA00.A7h(c2kt, "action_context");
                                                        c62112rgA00.A7h(c2kr, "target");
                                                        c62112rgA00.Beo();
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } else if (str2.equals("AdsCreation") && A0E()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.adscreation.tabtoolbarbutton.adstoolbarbutton.AdsButtonTabButtonImplementation", "onVisible");
                                            final AdsButtonTabButtonImplementation adsButtonTabButtonImplementation = this.A02;
                                            C24750yX.A0G(c41681s6, 0);
                                            C1tP c1tP = (C1tP) C273418w.A0D(adsButtonTabButtonImplementation.A03);
                                            FbUserSession fbUserSession2 = adsButtonTabButtonImplementation.A02;
                                            if (c1tP.A02(fbUserSession2, false) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320055931649992L)) {
                                                C0M4 c0m4 = adsButtonTabButtonImplementation.A09.A00;
                                                C3LW c3lw = (C3LW) c0m4.get();
                                                EnumC25969CLp enumC25969CLp = EnumC25969CLp.A03;
                                                if (c3lw.A03(fbUserSession2, enumC25969CLp)) {
                                                    long jAxM = C273418w.A0B(((C3LW) c0m4.get()).A01).AxM(C23A.A0i.A06(EnumC25969CLp.A02.storageKey), 0L);
                                                    if (jAxM != 0) {
                                                        adsButtonTabButtonImplementation.A06.A00.get();
                                                        if (System.currentTimeMillis() - jAxM > 172800000) {
                                                            ((C3LW) c0m4.get()).A01(fbUserSession2, enumC25969CLp);
                                                            Context context2 = c41681s6.A0C;
                                                            int dimensionPixelSize = context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
                                                            int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                                                            I04 i04A01 = ((JWD) adsButtonTabButtonImplementation.A0A.A00.get()).A01(context2);
                                                            adsButtonTabButtonImplementation.A00 = i04A01;
                                                            i04A01.A0M(2132034638);
                                                            I04 i04 = adsButtonTabButtonImplementation.A00;
                                                            if (i04 != null) {
                                                                i04.A03 = -1;
                                                                i04.A0K();
                                                            }
                                                            I04 i042 = adsButtonTabButtonImplementation.A00;
                                                            if (i042 != null) {
                                                                I04.A00(i042).setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                                                            }
                                                            I04 i043 = adsButtonTabButtonImplementation.A00;
                                                            if (i043 != null) {
                                                                i043.A0O(new HMQ() { // from class: X.3Px
                                                                    @Override // p000X.HMQ
                                                                    public final void CaN(I04 i044) {
                                                                        I04 i045 = adsButtonTabButtonImplementation.A00;
                                                                        if (i045 == null || !i045.A0Y) {
                                                                            return;
                                                                        }
                                                                        i045.A07();
                                                                    }
                                                                });
                                                            }
                                                            I04 i044 = adsButtonTabButtonImplementation.A00;
                                                            if (i044 != null) {
                                                                C3K9.A00(c41681s6, adsButtonTabButtonImplementation.A0B, new DJD(i044));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            if (!str2.equals("BusinessInboxFiltersButton") || !A0F()) {
                                                if (str2.equals("BusinessInboxChannelCreationButton") && A0G()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.publicchats.inboxtoolbar.biimchannelcreationtabbutton.BiimChannelCreationTabButtonImplementation", "onVisible");
                                                    C273418w.A0G(this.A04.A03);
                                                    C22369AkV.A03(CO7.A03, null, 144, 2, 86, 19);
                                                }
                                            }
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.filters.tabtoolbarbutton.BusinessInboxFiltersTabButtonImplementation", "onVisible");
                                            BusinessInboxFiltersTabButtonImplementation businessInboxFiltersTabButtonImplementation = this.A03;
                                            C24750yX.A0G(c41681s6, 0);
                                            boolean zA01 = ((C35331fn) AbstractC29061Hl.A06(businessInboxFiltersTabButtonImplementation.A02, 69567)).A01();
                                            C3HQ c3hq = (C3HQ) C273418w.A0D(businessInboxFiltersTabButtonImplementation.A05);
                                            C209569xr c209569xr = (C209569xr) C273418w.A0D(c3hq.A01);
                                            C0M4 c0m42 = c3hq.A00.A00;
                                            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                                            C28051Cd c28051Cd = zA01 ? C23A.A09 : C23A.A0W;
                                            C24750yX.A0F(c28051Cd);
                                            boolean zAc7 = fbSharedPreferencesA0R.Ac7(c28051Cd, false);
                                            FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
                                            C28051Cd c28051Cd2 = zA01 ? C23A.A0B : C23A.A0Y;
                                            C24750yX.A0F(c28051Cd2);
                                            long jA06 = C18O.A06(fbSharedPreferencesA0R2, c28051Cd2);
                                            FbSharedPreferences fbSharedPreferencesA0R3 = C18N.A0R(c0m42);
                                            C28051Cd c28051Cd3 = zA01 ? C23A.A0A : C23A.A0X;
                                            C24750yX.A0F(c28051Cd3);
                                            if (c209569xr.A02(fbSharedPreferencesA0R3.Atr(c28051Cd3, 0), jA06, 86400000L, 3L, zAc7)) {
                                                if (businessInboxFiltersTabButtonImplementation.A03 == null) {
                                                    JWD jwd = (JWD) C273418w.A0D(businessInboxFiltersTabButtonImplementation.A04);
                                                    Context contextA00 = C41681s6.A00(c41681s6);
                                                    I04 i04A012 = jwd.A01(contextA00);
                                                    businessInboxFiltersTabButtonImplementation.A03 = i04A012;
                                                    i04A012.A0M(zA01 ? 2132019156 : 2132019158);
                                                    int dimensionPixelSize3 = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
                                                    int dimensionPixelSize4 = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
                                                    I04 i045 = businessInboxFiltersTabButtonImplementation.A03;
                                                    if (i045 != null) {
                                                        I04.A00(i045).setPadding(dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4);
                                                    }
                                                    I04 i046 = businessInboxFiltersTabButtonImplementation.A03;
                                                    if (i046 != null) {
                                                        i046.A03 = -1;
                                                        i046.A0O(new HMQ() { // from class: X.3Py
                                                            @Override // p000X.HMQ
                                                            public final void CaN(I04 i047) {
                                                                C24750yX.A0G(i047, 0);
                                                                i047.A07();
                                                            }
                                                        });
                                                    }
                                                }
                                                I04 i047 = businessInboxFiltersTabButtonImplementation.A03;
                                                if (i047 != null) {
                                                    C3K9.A00(c41681s6, businessInboxFiltersTabButtonImplementation.A06, new DJD(i047));
                                                }
                                                C209569xr c209569xr2 = (C209569xr) C273418w.A0D(((C3HQ) C273418w.A0D(businessInboxFiltersTabButtonImplementation.A05)).A01);
                                                C28051Cd c28051Cd4 = zA01 ? C23A.A0A : C23A.A0X;
                                                C24750yX.A0F(c28051Cd4);
                                                C28051Cd c28051Cd5 = zA01 ? C23A.A0B : C23A.A0Y;
                                                C24750yX.A0F(c28051Cd5);
                                                c209569xr2.A01(c28051Cd4, c28051Cd5);
                                            }
                                        }
                                        if (zA0F) {
                                            C0CT.A00(c1ye.A00, 820237276);
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 336774747:
                if (str.equals("MoreToolbarButtons")) {
                    c34722GeF = new C30453ENt(context2, c0x02, fbUserSession2, interfaceC875145m2, interfaceC883249o2, multiSelectBroadcastReceiver$BulkActionsConfig2, migColorScheme2, c33901cz2);
                    break;
                }
                throw C18P.A0h(str);
            case 669392770:
                if (str.equals("FbToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context2, c0x02, fbUserSession2, interfaceC875145m2, interfaceC883249o2, multiSelectBroadcastReceiver$BulkActionsConfig2, migColorScheme2, c33901cz2) { // from class: X.3Ou
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context2;
                            this.A03 = fbUserSession2;
                            this.A02 = c0x02;
                            this.A06 = interfaceC883249o2;
                            this.A05 = interfaceC875145m2;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig2;
                            this.A09 = migColorScheme2;
                            this.A0A = c33901cz2;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1408962113:
                if (str.equals("BusinessToolsToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context2, c0x02, fbUserSession2, interfaceC875145m2, interfaceC883249o2, multiSelectBroadcastReceiver$BulkActionsConfig2, migColorScheme2, c33901cz2) { // from class: X.3Or
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context2;
                            this.A03 = fbUserSession2;
                            this.A02 = c0x02;
                            this.A06 = interfaceC883249o2;
                            this.A05 = interfaceC875145m2;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig2;
                            this.A09 = migColorScheme2;
                            this.A0A = c33901cz2;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1503640876:
                if (str.equals("MoreToolbarButtonsRedesign")) {
                    c34722GeF = new C34722GeF(context2, c0x02, fbUserSession2, interfaceC875145m2, interfaceC883249o2, multiSelectBroadcastReceiver$BulkActionsConfig2, migColorScheme2, c33901cz2);
                    break;
                }
                throw C18P.A0h(str);
            case 2061946505:
                if (str.equals("JewelToolbarButtons")) {
                    c34722GeF = new InterfaceC89354Es(context2, c0x02, fbUserSession2, interfaceC875145m2, interfaceC883249o2, multiSelectBroadcastReceiver$BulkActionsConfig2, migColorScheme2, c33901cz2) { // from class: X.3Ox
                        public final Context A01;
                        public final C0X0 A02;
                        public final FbUserSession A03;
                        public final InterfaceC875145m A05;
                        public final InterfaceC883249o A06;
                        public final MultiSelectBroadcastReceiver$BulkActionsConfig A08;
                        public final MigColorScheme A09;
                        public final C33901cz A0A;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A01 = context2;
                            this.A03 = fbUserSession2;
                            this.A02 = c0x02;
                            this.A06 = interfaceC883249o2;
                            this.A05 = interfaceC875145m2;
                            this.A08 = multiSelectBroadcastReceiver$BulkActionsConfig2;
                            this.A09 = migColorScheme2;
                            this.A0A = c33901cz2;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public List BHh() {
                            C18N.A19();
                            C1YE c1ye = this.A07;
                            C18N.A1F(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void Bur(View view, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0P(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CA4(String str2) {
                            C18N.A19();
                            C18Q.A0R(this.A07);
                        }

                        @Override // p000X.InterfaceC89354Es
                        public boolean CDO(String str2) {
                            C18N.A19();
                            C18Q.A0S(this.A07);
                            return false;
                        }

                        @Override // p000X.InterfaceC89354Es
                        public void CeT(C41681s6 c41681s6, String str2, String str3, int i) {
                            C18N.A19();
                            C18Q.A0Q(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = c34722GeF;
    }
}
