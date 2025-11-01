package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34740GeX implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public C1YE A06;
    public InterfaceC36308HNj A07;
    public MessengerKidsProfileSetting A08;
    public Object A09;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079 A[Catch: Exception -> 0x007e, all -> 0x0084, TryCatch #0 {Exception -> 0x007e, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0048, B:21:0x0074, B:23:0x007b, B:22:0x0079, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC165597oP.A00(86);
            c1ye.A02("messaging.messengerkids.core.mesettings.MessengerKidsProfileSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47578Mki.A00 != i || (bool = AbstractC47578Mki.A01) == null) ? AbstractC47578Mki.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (ECJ.A0F(fbUserSession).A03(fbUserSession, 35)) {
                            Context context = this.A00;
                            C24750yX.A0G(context, 1);
                            MessengerKidsProfileSetting messengerKidsProfileSetting = new MessengerKidsProfileSetting();
                            messengerKidsProfileSetting.A00 = context;
                            messengerKidsProfileSetting.A01 = fbUserSession;
                            messengerKidsProfileSetting.A05 = C273318u.A00(99062);
                            messengerKidsProfileSetting.A03 = C273318u.A00(98361);
                            messengerKidsProfileSetting.A04 = C27791Ba.A00(context, 65619);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = messengerKidsProfileSetting;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A09 = obj;
                    }
                } catch (Exception e) {
                    this.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItem");
        c1ye.A00();
        return null;
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        boolean z;
        ImmutableList immutableListM410of;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItems");
        try {
            if (!str.equals("MessengerKids") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.messengerkids.core.mesettings.MessengerKidsProfileSetting", "createSettingsRowItems");
            try {
                try {
                    MessengerKidsProfileSetting messengerKidsProfileSetting = this.A08;
                    InterfaceC36308HNj interfaceC36308HNj = this.A07;
                    Context context = this.A00;
                    C24750yX.A0I(interfaceC36308HNj, context);
                    C24750yX.A0G(migColorScheme, 2);
                    boolean zA04 = C0Nt.A04(context.getPackageManager(), "com.facebook.katana");
                    C32780Fbb c32780Fbb = (C32780Fbb) AbstractC29061Hl.A06(messengerKidsProfileSetting.A01, 99063);
                    List list = c32780Fbb.A04;
                    if (list == null || list.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                        C33806Fw2 c33806Fw2 = (C33806Fw2) C273418w.A0D(messengerKidsProfileSetting.A05);
                        String str2 = zA04 ? "mk_fb_installed" : "mk_fb_not_installed";
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33806Fw2.A00), "mk_messenger_me_tab");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("action", str2);
                            c62112rgA0A.Beo();
                        }
                    }
                    if (!zA04 || z) {
                        immutableListM410of = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        List<C27646CzH> list2 = c32780Fbb.A04;
                        if (list2 != null) {
                            list2.size();
                            int i = 0;
                            for (C27646CzH c27646CzH : list2) {
                                int i2 = c27646CzH.A00;
                                i += i2;
                                C109815Cy c109815Cy = new C109815Cy(new PicSquare(ImmutableList.m411of((Object) new PicSquareUrlWithSize(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a), c27646CzH.A02()))), "", 0);
                                C109485Br c109485BrA01 = i2 > 0 ? AbstractC157487a7.A01(migColorScheme, "", i2) : null;
                                GRY gryA00 = GRY.A00();
                                gryA00.A02(c27646CzH.A01());
                                gryA00.A01 = c109815Cy;
                                gryA00.A03 = c109485BrA01;
                                builder.add((Object) GLA.A00(gryA00, new DRK(0, AnonymousClass001.A0v(list2), interfaceC36308HNj, c27646CzH, messengerKidsProfileSetting, context)));
                            }
                            c32780Fbb.A00 = i;
                        }
                        immutableListM410of = builder.build();
                    }
                    C24750yX.A0C(immutableListM410of);
                    C32780Fbb c32780Fbb2 = (C32780Fbb) AbstractC29061Hl.A06(messengerKidsProfileSetting.A01, 99063);
                    if (!c32780Fbb2.A05 && immutableListM410of.size() > 3) {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        List list3 = c32780Fbb2.A04;
                        int i3 = c32780Fbb2.A00;
                        if (list3 != null) {
                            int i4 = 0;
                            do {
                                ECF.A1V(builder2, immutableListM410of, i4);
                                i3 -= ((C27646CzH) list3.get(i4)).A00;
                                i4++;
                            } while (i4 < 2);
                        }
                        GRY gryA002 = GRY.A00();
                        GRY.A01(context, gryA002, 2132026253);
                        gryA002.A02 = new Gv2(interfaceC36308HNj, messengerKidsProfileSetting, 18);
                        gryA002.A03 = i3 == 0 ? null : AbstractC157487a7.A01(migColorScheme, "", i3);
                        immutableListM410of = AbstractC22358AkJ.A0r(builder2, new GLA(gryA002));
                    }
                    return immutableListM410of;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void dispose() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.messengerkids.core.mesettings.MessengerKidsProfileSetting", "dispose");
                try {
                    try {
                        MessengerKidsProfileSetting messengerKidsProfileSetting = this.A08;
                        FbUserSession fbUserSession = messengerKidsProfileSetting.A01;
                        C32780Fbb c32780Fbb = (C32780Fbb) AbstractC29061Hl.A06(fbUserSession, 99063);
                        c32780Fbb.A05 = false;
                        c32780Fbb.A00 = 0;
                        C4EB c4eb = messengerKidsProfileSetting.A02;
                        if (c4eb != null) {
                            c4eb.DGl();
                        }
                        messengerKidsProfileSetting.A02 = null;
                        ((C48Q) AbstractC29061Hl.A06(fbUserSession, 100997)).Cwp(null);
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

    @Override // p000X.HQR
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "init");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.messengerkids.core.mesettings.MessengerKidsProfileSetting", "init");
                try {
                    try {
                        MessengerKidsProfileSetting messengerKidsProfileSetting = this.A08;
                        InterfaceC36308HNj interfaceC36308HNj = this.A07;
                        Context context = this.A00;
                        C24750yX.A0I(interfaceC36308HNj, context);
                        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                        if (dimensionPixelSize > 0) {
                            if (messengerKidsProfileSetting.A02 == null) {
                                C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(messengerKidsProfileSetting.A04)), new EGR(messengerKidsProfileSetting, 8), "com.facebook.orca.ACTION_KIDS_ENTRY_CHANGED");
                                messengerKidsProfileSetting.A02 = c28301DrA0N;
                                c28301DrA0N.Cm1();
                                EXn eXn = (EXn) AbstractC29061Hl.A06(messengerKidsProfileSetting.A01, 100997);
                                ((C48Q) eXn).A01 = new EXj(0, eXn, messengerKidsProfileSetting, interfaceC36308HNj);
                            }
                            C48Q c48q = (C48Q) AbstractC29061Hl.A06(messengerKidsProfileSetting.A01, 100997);
                            Integer num = C0RG.A00;
                            FXD fxd = new FXD();
                            fxd.A02 = num;
                            fxd.A00 = dimensionPixelSize;
                            fxd.A01 = dimensionPixelSize;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c48q.DCN(fxd);
                        }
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
}
