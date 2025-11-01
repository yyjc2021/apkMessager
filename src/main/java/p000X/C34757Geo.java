package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.photosrow.MessengerThreadSettingsPhotosRow;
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

/* renamed from: X.Geo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34757Geo implements HQT {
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
    public MessengerThreadSettingsPhotosRow A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0079 A[Catch: Exception -> 0x00c7, all -> 0x00cd, TryCatch #0 {Exception -> 0x00c7, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:17:0x0039, B:19:0x0049, B:21:0x004d, B:23:0x0053, B:25:0x005b, B:27:0x0065, B:29:0x0070, B:34:0x007c, B:35:0x00c4, B:33:0x0079, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:47:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        C183368jz c183368jz;
        ImmutableList immutableList2;
        int iIndexOf;
        int iIndexOf2;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.photosrow.MessengerThreadSettingsPhotosRow");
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
                        if (c32825Fcs == null || (immutableList = c32825Fcs.A03) == null || immutableList.isEmpty()) {
                            obj = C1Y5.A03;
                            this.A0J = obj;
                        } else {
                            EnumC32496FMo enumC32496FMo = EnumC32496FMo.PHOTO;
                            if (AbstractC34385GLa.A00(enumC32496FMo, c33901cz) && (c183368jz = (C183368jz) c33901cz.A01(C183368jz.class)) != null && ((iIndexOf = (immutableList2 = c183368jz.A01).indexOf(EnumC32496FMo.INFO)) == -1 || ((iIndexOf2 = immutableList2.indexOf(enumC32496FMo)) != -1 && iIndexOf2 < iIndexOf))) {
                                Context context = this.A01;
                                ThreadKey threadKey = this.A05;
                                MigColorScheme migColorScheme = this.A0C;
                                FbUserSession fbUserSession = this.A03;
                                AbstractC93764aE.A0k(2, context, threadKey, migColorScheme);
                                C24750yX.A0G(fbUserSession, 5);
                                MessengerThreadSettingsPhotosRow messengerThreadSettingsPhotosRow = new MessengerThreadSettingsPhotosRow();
                                messengerThreadSettingsPhotosRow.A05 = c33901cz;
                                messengerThreadSettingsPhotosRow.A00 = context;
                                messengerThreadSettingsPhotosRow.A03 = threadKey;
                                messengerThreadSettingsPhotosRow.A04 = migColorScheme;
                                messengerThreadSettingsPhotosRow.A01 = fbUserSession;
                                HTL htl = (HTL) C271918d.A00(634).get();
                                C24750yX.A0G(htl, 5);
                                G4M g4m = new G4M();
                                g4m.A04 = c33901cz;
                                g4m.A00 = context;
                                g4m.A02 = threadKey;
                                g4m.A03 = migColorScheme;
                                g4m.A01 = htl;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                messengerThreadSettingsPhotosRow.A02 = g4m;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = messengerThreadSettingsPhotosRow;
                                obj = C1Y5.A02;
                            }
                            this.A0J = obj;
                        }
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
                strArr[0] = "page_photos";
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
            if (!str.equals("page_photos") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.photosrow.MessengerThreadSettingsPhotosRow", "getRow");
            try {
                try {
                    MessengerThreadSettingsPhotosRow messengerThreadSettingsPhotosRow = this.A0I;
                    G4M g4m = messengerThreadSettingsPhotosRow.A02;
                    FbUserSession fbUserSession = messengerThreadSettingsPhotosRow.A01;
                    C24750yX.A0G(fbUserSession, 0);
                    C32825Fcs c32825Fcs = (C32825Fcs) g4m.A04.A02(null, C32825Fcs.class);
                    if (c32825Fcs == null || (immutableListM410of = c32825Fcs.A03) == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C24750yX.A0F(immutableListM410of);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListM410of);
                    Iterator<E> it = immutableListM410of.iterator();
                    while (it.hasNext()) {
                        C32684FWa c32684FWa = (C32684FWa) it.next();
                        C24750yX.A0F(c32684FWa);
                        C5VS c5vsA00 = C5VS.A00();
                        c5vsA00.A02();
                        c5vsA00.A03(c32684FWa.A01);
                        c5vsA00.A0F = c32684FWa.A00;
                        arrayListA1R.add(new SharedMedia(AbstractC93734aB.A0p(c5vsA00), "", "", c32684FWa.A02));
                    }
                    ImmutableList immutableListA02 = C1C4.A02(builderA0x, arrayListA1R);
                    long j = G4M.A05;
                    C24750yX.A0F(immutableListA02);
                    MigColorScheme migColorScheme = g4m.A03;
                    C35010Gj2 c35010Gj2 = new C35010Gj2(fbUserSession, g4m, immutableListM410of);
                    C24750yX.A0J(immutableListA02, migColorScheme);
                    C59S c59s = new C59S();
                    c59s.A00 = j;
                    c59s.A03 = immutableListA02;
                    c59s.A02 = migColorScheme;
                    c59s.A01 = c35010Gj2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return new C35532Gtv(c59s, FND.A21);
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
