package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class AV0 implements Runnable {
    public static final String __redex_internal_original_name = "VideoExpressionLoader$loadStandardEffectsWithArtLoader$1$onLoadSucceeded$1";
    public final /* synthetic */ C209399xV A00;
    public final /* synthetic */ C175488Hc A01;
    public final /* synthetic */ C208199uW A02;
    public final /* synthetic */ C21065A0w A03;
    public final /* synthetic */ boolean A04;

    public AV0(C209399xV c209399xV, C175488Hc c175488Hc, C208199uW c208199uW, C21065A0w c21065A0w, boolean z) {
        this.A03 = c21065A0w;
        this.A01 = c175488Hc;
        this.A00 = c209399xV;
        this.A04 = z;
        this.A02 = c208199uW;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        int i;
        LinkedHashSet linkedHashSet;
        Number number;
        int iIntValue;
        boolean z;
        C9YA c9ya;
        C21065A0w c21065A0w = this.A03;
        EnumC94414bQ enumC94414bQ = c21065A0w.A00;
        if (enumC94414bQ != null) {
            C208199uW c208199uW = this.A02;
            C175488Hc c175488Hc = this.A01;
            if (enumC94414bQ == EnumC94414bQ.A06) {
                z = true;
                c9ya = C9YA.A04;
            } else {
                z = false;
                c9ya = C9YA.A02;
            }
            c208199uW.A07 = c9ya;
            if (z) {
                List list = C175488Hc.A0a;
                C0M4 c0m4 = c175488Hc.A0G.A00;
                if (((C175178Fp) c0m4.get()).A01()) {
                    ((C175178Fp) c0m4.get()).A00(false);
                }
            }
        }
        LinkedHashMap linkedHashMap = c21065A0w.A03;
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B3 = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B4 = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B5 = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B6 = AbstractC165607oQ.A1B();
        C175488Hc c175488Hc2 = this.A01;
        C198709aA c198709aA = c21065A0w.A01;
        List list2 = C175488Hc.A0a;
        c175488Hc2.A01 = c198709aA;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((AbstractC36549HYc) C273418w.A0D(c175488Hc2.A07)).A03(new C42557KCd(countDownLatch, 0));
        try {
            countDownLatch.await();
            C209399xV c209399xV = this.A00;
            ImmutableMap immutableMap = c209399xV.A02;
            C209279xH c209279xH = (C209279xH) immutableMap.get(C8I3.EFFECT);
            if (c209279xH == null || c209279xH.A00 <= 0) {
                i = 0;
            } else {
                C273418w.A0G(c175488Hc2.A0E);
                i = 5;
            }
            EnumMap enumMap = new EnumMap(C8I3.class);
            C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMap.values());
            while (c4ggA0e.hasNext()) {
                C209279xH c209279xH2 = (C209279xH) c4ggA0e.next();
                if (c209279xH2 != null) {
                    AnonymousClass001.A1E(c209279xH2.A01, enumMap, c209279xH2.A00);
                }
            }
            Iterator itA11 = AnonymousClass001.A11(linkedHashMap);
            int i2 = 0;
            while (itA11.hasNext()) {
                C4GG c4ggA0e2 = C18N.A0e((ImmutableCollection) C18N.A0o(itA11));
                while (c4ggA0e2.hasNext()) {
                    BaseItem baseItem = (BaseItem) c4ggA0e2.next();
                    if (baseItem instanceof EffectItem) {
                        EffectItem effectItem = (EffectItem) baseItem;
                        if (effectItem.A0G == EnumC44898LAw.A01) {
                            if (((BaseItem) effectItem).A01 != null && i2 < i) {
                                C2DT.A03(EnumC49262Fc.A03, (C2DT) C273418w.A0D(c175488Hc2.A0K), null, C2CD.A00(((BaseItem) effectItem).A02), CallerContext.A06(C175488Hc.class));
                                i2++;
                            }
                            C8I3 c8i3 = ((BaseItem) effectItem).A04;
                            if (c8i3 != null && enumMap.containsKey(c8i3) && (number = (Number) enumMap.get(c8i3)) != null && (iIntValue = number.intValue()) > 0) {
                                c175488Hc2.A09(c209399xV.A00, effectItem, null, false, this.A04, false, false);
                                AnonymousClass001.A1E(c8i3, enumMap, iIntValue - 1);
                            }
                            String str = ((BaseItem) effectItem).A09;
                            if (str != null && str.equals(c209399xV.A04)) {
                                c175488Hc2.A09(c209399xV.A00, effectItem, null, false, this.A04, false, true);
                            }
                            if (c8i3 != null) {
                                switch (c8i3.ordinal()) {
                                    case 0:
                                        linkedHashSetA1B2.add(baseItem);
                                        c175488Hc2.A09(c209399xV.A00, effectItem, null, false, this.A04, false, false);
                                        break;
                                    case 4:
                                        if (effectItem.A0F != null) {
                                            linkedHashSet = linkedHashSetA1B5;
                                            linkedHashSet.add(baseItem);
                                            break;
                                        } else {
                                            String strA0x = C18N.A0x(Locale.US, "Interactive effect %s without metadata", Arrays.copyOf(C18N.A1a(effectItem.A01()), 1));
                                            C0NH c0nhA06 = C273418w.A06(c175488Hc2.A0I);
                                            C09E c09eA01 = C09D.A01("rtc_msqrd_art_loader", strA0x);
                                            c09eA01.A00 = 1;
                                            c0nhA06.DBH(new C09D(c09eA01));
                                            break;
                                        }
                                    case 9:
                                        linkedHashSet = linkedHashSetA1B3;
                                        linkedHashSet.add(baseItem);
                                        break;
                                    case 12:
                                        linkedHashSet = linkedHashSetA1B4;
                                        linkedHashSet.add(baseItem);
                                        break;
                                    case 13:
                                        linkedHashSetA1B6.add(baseItem);
                                        break;
                                }
                            }
                            linkedHashSet = linkedHashSetA1B;
                            linkedHashSet.add(baseItem);
                        }
                    }
                }
            }
            FbUserSession fbUserSession = c175488Hc2.A05;
            C175608Hp c175608Hp = (C175608Hp) AbstractC29061Hl.A06(fbUserSession, 67694);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) linkedHashSetA1B);
            C24750yX.A0G(immutableListCopyOf, 0);
            c175608Hp.A0A = immutableListCopyOf;
            C175608Hp c175608Hp2 = (C175608Hp) AbstractC29061Hl.A06(fbUserSession, 67694);
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) linkedHashSetA1B5);
            C24750yX.A0G(immutableListCopyOf2, 0);
            c175608Hp2.A09 = immutableListCopyOf2;
            C175608Hp c175608Hp3 = (C175608Hp) AbstractC29061Hl.A06(fbUserSession, 67694);
            ImmutableList immutableListCopyOf3 = ImmutableList.copyOf((Collection) linkedHashSetA1B2);
            C24750yX.A0G(immutableListCopyOf3, 0);
            c175608Hp3.A0B = immutableListCopyOf3;
            C175608Hp c175608Hp4 = (C175608Hp) AbstractC29061Hl.A06(fbUserSession, 67694);
            ImmutableList immutableListCopyOf4 = ImmutableList.copyOf((Collection) linkedHashSetA1B4);
            C24750yX.A0G(immutableListCopyOf4, 0);
            c175608Hp4.A07 = immutableListCopyOf4;
            if (!((C208539va) C273418w.A0D(c175488Hc2.A0H)).A00()) {
                C175608Hp c175608Hp5 = (C175608Hp) AbstractC29061Hl.A06(fbUserSession, 67694);
                ImmutableList immutableListCopyOf5 = ImmutableList.copyOf((Collection) linkedHashSetA1B3);
                C24750yX.A0G(immutableListCopyOf5, 0);
                c175608Hp5.A04 = immutableListCopyOf5;
                InterfaceC21939Acy interfaceC21939Acy = c175608Hp5.A00;
                if (interfaceC21939Acy != null) {
                    interfaceC21939Acy.Bqe();
                }
            }
            c175488Hc2.A00 = TimeUnit.MILLISECONDS.toSeconds(C273418w.A01(c175488Hc2.A0C));
            C175488Hc.A02(c175488Hc2, this.A02);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
