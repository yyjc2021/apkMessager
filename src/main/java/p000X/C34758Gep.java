package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.productsrow.MessengerThreadSettingsProductsRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gep, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34758Gep implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public MessengerThreadSettingsProductsRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c A[Catch: Exception -> 0x00a1, all -> 0x00a7, TryCatch #1 {Exception -> 0x00a1, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:17:0x0039, B:19:0x0049, B:21:0x004d, B:23:0x0053, B:25:0x005b, B:27:0x009e, B:26:0x009c, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:39:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.productsrow.MessengerThreadSettingsProductsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182878j6.A00 != i || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        C32825Fcs c32825Fcs = (C32825Fcs) c33901cz.A01(C32825Fcs.class);
                        if (c32825Fcs == null || (immutableList = c32825Fcs.A04) == null || immutableList.isEmpty() || !AbstractC34385GLa.A00(EnumC32496FMo.PRODUCT, c33901cz)) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A03;
                            ThreadKey threadKey = this.A05;
                            MigColorScheme migColorScheme = this.A0C;
                            AbstractC93764aE.A0k(2, context, fbUserSession, threadKey);
                            C24750yX.A0G(migColorScheme, 5);
                            MessengerThreadSettingsProductsRow messengerThreadSettingsProductsRow = new MessengerThreadSettingsProductsRow();
                            messengerThreadSettingsProductsRow.A07 = c33901cz;
                            messengerThreadSettingsProductsRow.A00 = context;
                            messengerThreadSettingsProductsRow.A01 = fbUserSession;
                            messengerThreadSettingsProductsRow.A05 = threadKey;
                            messengerThreadSettingsProductsRow.A06 = migColorScheme;
                            messengerThreadSettingsProductsRow.A04 = C273318u.A00(634);
                            messengerThreadSettingsProductsRow.A03 = C273318u.A00(68229);
                            messengerThreadSettingsProductsRow.A02 = AbstractC29061Hl.A02(fbUserSession, 67361);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = messengerThreadSettingsProductsRow;
                            obj = C1Y5.A02;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0K;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "page_products";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        ImmutableList immutableListM410of;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            if (!str.equals("page_products") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.productsrow.MessengerThreadSettingsProductsRow", "getRow");
            try {
                try {
                    MessengerThreadSettingsProductsRow messengerThreadSettingsProductsRow = this.A0I;
                    C32825Fcs c32825Fcs = (C32825Fcs) messengerThreadSettingsProductsRow.A07.A02(null, C32825Fcs.class);
                    if (c32825Fcs == null || (immutableListM410of = c32825Fcs.A04) == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C24750yX.A0F(immutableListM410of);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListM410of);
                    Iterator<E> it = immutableListM410of.iterator();
                    while (it.hasNext()) {
                        C32685FWb c32685FWb = (C32685FWb) it.next();
                        C24750yX.A0F(c32685FWb);
                        C5VS c5vsA00 = C5VS.A00();
                        c5vsA00.A02();
                        c5vsA00.A03(c32685FWb.A01);
                        c5vsA00.A0F = c32685FWb.A00;
                        arrayListA1R.add(new SharedMedia(AbstractC93734aB.A0p(c5vsA00), "", "", c32685FWb.A02));
                    }
                    ImmutableList immutableListA02 = C1C4.A02(builderA0x, arrayListA1R);
                    long j = MessengerThreadSettingsProductsRow.A08;
                    C24750yX.A0F(immutableListA02);
                    MigColorScheme migColorScheme = messengerThreadSettingsProductsRow.A06;
                    C35009Gj1 c35009Gj1 = new C35009Gj1(messengerThreadSettingsProductsRow);
                    C24750yX.A0J(immutableListA02, migColorScheme);
                    C59S c59s = new C59S();
                    c59s.A00 = j;
                    c59s.A03 = immutableListA02;
                    c59s.A02 = migColorScheme;
                    c59s.A01 = c35009Gj1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return new C35532Gtv(c59s, FND.A23);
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

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
