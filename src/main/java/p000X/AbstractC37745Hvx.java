package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.LocationSharingPresenterState;
import com.facebook.locationsharing.core.models.PointOfInterest;
import com.facebook.locationsharing.core.models.PointOfInterestViewModel;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hvx */
/* loaded from: classes8.dex */
public abstract class AbstractC37745Hvx extends AbstractC40147J2l {
    public static final List A07 = AnonymousClass001.A0t();
    public JB3 A00;
    public InterfaceC44211Kst A01;
    public JAP A02;
    public C41844JqP A03;
    public String A04;
    public List A05;
    public boolean A06;

    public static final ImmutableMap A05(ImmutableList immutableList) {
        ImmutableMap.Builder builderBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(immutableList.size());
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            LiveLocationSharer liveLocationSharer = (LiveLocationSharer) c4ggA0e.next();
            builderBuilderWithExpectedSize.put(liveLocationSharer.A04, liveLocationSharer);
        }
        ImmutableMap immutableMapBuild = builderBuilderWithExpectedSize.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    public static void A06(EnumC39814IvL enumC39814IvL, AbstractC37745Hvx abstractC37745Hvx, String str, Throwable th, Object... objArr) {
        InterfaceC44211Kst interfaceC44211Kst = abstractC37745Hvx.A01;
        if (interfaceC44211Kst != null) {
            Thread threadCurrentThread = Thread.currentThread();
            Thread threadA15 = AbstractC36437HSs.A15();
            String strA0k = AbstractC10760Rg.A0k(String.format(Locale.US, str, objArr), " thread=", threadCurrentThread.getName());
            String str2 = abstractC37745Hvx.A04;
            interfaceC44211Kst.Beq(enumC39814IvL, str2, strA0k, th);
            if (abstractC37745Hvx.A06 || threadCurrentThread.getId() == threadA15.getId()) {
                return;
            }
            interfaceC44211Kst.Beq(EnumC39814IvL.WARN, str2, "Not running in main thread.", null);
            abstractC37745Hvx.A06 = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x005f, code lost:
    
        if (r57.equals("MAP_CENTERED") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x008b, code lost:
    
        if (r57.equals("MAP_MOVED") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0094, code lost:
    
        if (r57.equals("ERROR") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x00bd, code lost:
    
        if (r57.equals("SHARERS_UPDATED") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x00d1, code lost:
    
        if (r57.equals("POINTS_OF_INTEREST_SELECTED") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x00db, code lost:
    
        if (r57.equals("CURRENT_TIME_UPDATED") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x00e5, code lost:
    
        if (r57.equals("SHARER_SELECTED") == false) goto L279;
     */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x063b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(AbstractC37745Hvx abstractC37745Hvx, Object obj, String str) {
        char c;
        C41638Jku c41638JkuA01;
        JAP japA00;
        Location location;
        double d;
        double d2;
        double d3;
        int iFloor;
        String localizedMessage;
        int iFloor2;
        if (abstractC37745Hvx.A02 != null) {
            abstractC37745Hvx.A0A("Dispatch action. action=%s payload=\"%s\"", str, obj);
            C41844JqP c41844JqP = abstractC37745Hvx.A03;
            JAP jap = abstractC37745Hvx.A02;
            Object objM410of = obj;
            LocationSharingPresenterState locationSharingPresenterState = (LocationSharingPresenterState) jap.A01.A00(jap.A02);
            switch (str.hashCode()) {
                case -2116533376:
                    if (str.equals("SHARER_UNSELECTED")) {
                        c = 0;
                        Address address = null;
                        address = null;
                        switch (c) {
                            case 0:
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A0B = null;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                    abstractC37745Hvx.A0A("State changed. state=\"%s\"", japA00);
                                    abstractC37745Hvx.A02 = japA00;
                                    LocationSharingPresenterState locationSharingPresenterState2 = (LocationSharingPresenterState) japA00.A01.A00(japA00.A02);
                                    Location location2 = locationSharingPresenterState2.A04;
                                    Location location3 = locationSharingPresenterState2.A05;
                                    Address address2 = locationSharingPresenterState2.A02;
                                    ImmutableList.m410of();
                                    ImmutableList.m410of();
                                    boolean z = locationSharingPresenterState2.A0D;
                                    String str2 = locationSharingPresenterState2.A0C;
                                    C2N6.A07(str2, "userId");
                                    double d4 = 0.0d;
                                    if (location2 != null) {
                                        d = location2.A00;
                                        d2 = location2.A01;
                                    } else {
                                        d = 0.0d;
                                        d2 = 0.0d;
                                    }
                                    if (location3 != null) {
                                        d3 = location3.A00;
                                        d4 = location3.A01;
                                    } else {
                                        d3 = 0.0d;
                                    }
                                    String str3 = address2 != null ? address2.A01 : "";
                                    C2N6.A07(str3, "mapAddress");
                                    Location location4 = locationSharingPresenterState2.A04;
                                    ImmutableList immutableList = locationSharingPresenterState2.A07;
                                    ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableList.size());
                                    C4GG it = immutableList.iterator();
                                    while (it.hasNext()) {
                                        PointOfInterest pointOfInterest = (PointOfInterest) it.next();
                                        Location location5 = pointOfInterest.A00;
                                        long jA00 = -1;
                                        String str4 = pointOfInterest.A01;
                                        C2N6.A07(str4, "fullAddress");
                                        double d5 = location5.A00;
                                        double d6 = location5.A01;
                                        String str5 = pointOfInterest.A02;
                                        String str6 = pointOfInterest.A04;
                                        String str7 = pointOfInterest.A03;
                                        if (location4 != null) {
                                            jA00 = (long) JDK.A00(location4.A00, location4.A01, d5, d6);
                                        }
                                        PointOfInterestViewModel pointOfInterestViewModel = new PointOfInterestViewModel();
                                        pointOfInterestViewModel.A02 = jA00;
                                        C2N6.A07(str4, "fullAddress");
                                        pointOfInterestViewModel.A03 = str4;
                                        pointOfInterestViewModel.A00 = d5;
                                        pointOfInterestViewModel.A01 = d6;
                                        pointOfInterestViewModel.A04 = str5;
                                        pointOfInterestViewModel.A05 = str7;
                                        pointOfInterestViewModel.A06 = str6;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builderBuilderWithExpectedSize.add((Object) pointOfInterestViewModel);
                                    }
                                    ImmutableList immutableListBuild = builderBuilderWithExpectedSize.build();
                                    C2N6.A07(immutableListBuild, "pointOfInterestViewModels");
                                    int i = locationSharingPresenterState2.A00;
                                    String str8 = locationSharingPresenterState2.A0B;
                                    LiveLocationSession liveLocationSession = locationSharingPresenterState2.A03;
                                    if (liveLocationSession != null) {
                                        if (liveLocationSession.A01 != -1) {
                                            long jMax = (long) Math.max(r0 - locationSharingPresenterState2.A01, 0.0d);
                                            if (jMax == -1) {
                                                iFloor = -1;
                                            } else if (jMax > 0) {
                                                double d7 = jMax / 60000.0d;
                                                iFloor = (int) (d7 > 1.0d ? Math.floor(d7) : Math.ceil(d7));
                                            } else {
                                                iFloor = 0;
                                            }
                                            ImmutableList immutableList2 = locationSharingPresenterState2.A09;
                                            ImmutableList.Builder builderBuilderWithExpectedSize2 = ImmutableList.builderWithExpectedSize(immutableList2.size());
                                            Location location6 = locationSharingPresenterState2.A04;
                                            C4GG it2 = immutableList2.iterator();
                                            while (it2.hasNext()) {
                                                LiveLocationSharer liveLocationSharer = (LiveLocationSharer) it2.next();
                                                Location location7 = liveLocationSharer.A01;
                                                String str9 = liveLocationSharer.A04;
                                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                                double d8 = location7.A00;
                                                int iMax = (int) Math.max(AbstractC93734aB.A07(locationSharingPresenterState2.A01 - location7.A04), 0L);
                                                double d9 = location7.A01;
                                                C2N6.A07(str9, "userId");
                                                String str10 = liveLocationSharer.A05;
                                                String strA00 = C18M.A00(607);
                                                C2N6.A07(str10, strA00);
                                                Integer numA00 = location7.A00();
                                                HashSet hashSetA0m = ECJ.A0m(numA00, "status", hashSetA0x, hashSetA0x);
                                                boolean zContains = locationSharingPresenterState2.A0A.contains(str9);
                                                boolean zContains2 = locationSharingPresenterState2.A06.contains(str9);
                                                long j = locationSharingPresenterState2.A01;
                                                if (liveLocationSharer.A00 != -1) {
                                                    long jMax2 = (long) Math.max(r0 - j, 0.0d);
                                                    if (jMax2 == -1) {
                                                        iFloor2 = -1;
                                                    } else if (jMax2 <= 0) {
                                                        iFloor2 = 0;
                                                    } else {
                                                        double d10 = jMax2 / 60000.0d;
                                                        iFloor2 = (int) (d10 > 1.0d ? Math.floor(d10) : Math.ceil(d10));
                                                    }
                                                }
                                                long jA002 = location6 != null ? (long) JDK.A00(location7.A00, location7.A01, location6.A00, location6.A01) : -1L;
                                                String str11 = liveLocationSharer.A02;
                                                C2N6.A07(str11, "fullAddress");
                                                JYN jyn = new JYN();
                                                jyn.A0A = zContains2;
                                                jyn.A04 = jA002;
                                                C2N6.A07(str11, "fullAddress");
                                                jyn.A06 = str11;
                                                jyn.A00 = d8;
                                                jyn.A02 = iMax;
                                                jyn.A01 = d9;
                                                jyn.A03 = iFloor2;
                                                jyn.A0B = false;
                                                jyn.A05 = numA00;
                                                jyn.A0C = zContains;
                                                C2N6.A07(str9, "userId");
                                                jyn.A07 = str9;
                                                C2N6.A07(str10, strA00);
                                                jyn.A08 = str10;
                                                jyn.A09 = Collections.unmodifiableSet(hashSetA0m);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builderBuilderWithExpectedSize2.add((Object) jyn);
                                            }
                                            C4GG it3 = locationSharingPresenterState2.A08.iterator();
                                            while (it3.hasNext()) {
                                                String strA0h = AnonymousClass001.A0h(it3);
                                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                                C2N6.A07(strA0h, "userId");
                                                JYN jyn2 = new JYN();
                                                jyn2.A0A = false;
                                                jyn2.A04 = -1L;
                                                jyn2.A06 = "";
                                                jyn2.A00 = 0.0d;
                                                jyn2.A02 = 0;
                                                jyn2.A01 = 0.0d;
                                                jyn2.A03 = 0;
                                                jyn2.A0B = true;
                                                jyn2.A05 = null;
                                                jyn2.A0C = false;
                                                C2N6.A07(strA0h, "userId");
                                                jyn2.A07 = strA0h;
                                                jyn2.A08 = "";
                                                jyn2.A09 = Collections.unmodifiableSet(hashSetA0x2);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builderBuilderWithExpectedSize2.add((Object) jyn2);
                                            }
                                            ImmutableList immutableListBuild2 = builderBuilderWithExpectedSize2.build();
                                            C2N6.A07(immutableListBuild2, "sharerViewModels");
                                            JYM jym = new JYM(immutableListBuild, immutableListBuild2, str3, str8, str2, d, d2, d3, d4, iFloor, i, z);
                                            C37741Hvt c37741Hvt = AbstractC40544JIl.A00;
                                            boolean z2 = japA00.A04;
                                            Throwable th = japA00.A03;
                                            String str12 = null;
                                            if (th != null && ((((localizedMessage = th.getLocalizedMessage()) != null && !localizedMessage.isEmpty()) || (localizedMessage = th.getMessage()) != null) && !localizedMessage.isEmpty())) {
                                                str12 = localizedMessage;
                                            }
                                            JZ9 jz9 = new JZ9();
                                            jz9.A03 = z2;
                                            jz9.A02 = str12;
                                            jz9.A01 = jym;
                                            jz9.A00 = c37741Hvt;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (((AbstractC40147J2l) abstractC37745Hvx).A01) {
                                                ((AbstractC40147J2l) abstractC37745Hvx).A00.Cpr(jz9);
                                            }
                                            Iterator it4 = abstractC37745Hvx.A05.iterator();
                                            while (it4.hasNext()) {
                                                ((InterfaceC44212Ksu) it4.next()).Cpr(jz9);
                                            }
                                        }
                                    }
                                }
                                for (AbstractC37745Hvx abstractC37745Hvx2 : A07) {
                                    if (abstractC37745Hvx2 != abstractC37745Hvx) {
                                        A07(abstractC37745Hvx2, obj, str);
                                    }
                                }
                                return;
                            case 1:
                                japA00 = C41844JqP.A00((LocationSharingPresenterState) jap.A01.A00(jap.A02), null, false);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 2:
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A0B = (String) objM410of;
                                c41638JkuA01.A00 = -1;
                                c41638JkuA01.A0D = false;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 3:
                                long jA07 = AnonymousClass001.A07(obj);
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A01 = jA07;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 4:
                                int iA01 = AnonymousClass001.A01(obj);
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A00 = iA01;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 5:
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A0D = false;
                                c41638JkuA01.A02 = address;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 6:
                                if (obj == null) {
                                    objM410of = ImmutableList.m410of();
                                }
                                ImmutableList immutableList3 = locationSharingPresenterState.A09;
                                long j2 = locationSharingPresenterState.A01;
                                ImmutableList[] immutableListArr = {immutableList3, (ImmutableList) objM410of};
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                int i2 = 0;
                                do {
                                    C4GG c4ggA0e = C18N.A0e(immutableListArr[i2]);
                                    while (c4ggA0e.hasNext()) {
                                        LiveLocationSharer liveLocationSharer2 = (LiveLocationSharer) c4ggA0e.next();
                                        linkedHashMapA10.put(liveLocationSharer2.A04, liveLocationSharer2);
                                    }
                                    i2++;
                                } while (i2 < 2);
                                ImmutableList.Builder builderBuilderWithExpectedSize3 = ImmutableList.builderWithExpectedSize(linkedHashMapA10.size());
                                Iterator itA11 = AnonymousClass001.A11(linkedHashMapA10);
                                while (itA11.hasNext()) {
                                    LiveLocationSharer liveLocationSharer3 = (LiveLocationSharer) itA11.next();
                                    long j3 = liveLocationSharer3.A00;
                                    if (j3 == -1 || j3 > j2) {
                                        builderBuilderWithExpectedSize3.add((Object) liveLocationSharer3);
                                    }
                                }
                                ImmutableList immutableListA01 = C1C4.A01(builderBuilderWithExpectedSize3);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C4GG it5 = immutableListA01.iterator();
                                while (it5.hasNext()) {
                                    LiveLocationSharer liveLocationSharer4 = (LiveLocationSharer) it5.next();
                                    if (!TextUtils.equals(c41844JqP.A00, liveLocationSharer4.A04)) {
                                        builder.add((Object) liveLocationSharer4);
                                    }
                                }
                                ImmutableList immutableListBuild3 = builder.build();
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A09 = immutableListBuild3;
                                C2N6.A07(immutableListBuild3, "sharers");
                                C24750yX.A0G(immutableListBuild3, 0);
                                C24750yX.A0G(immutableList3, 1);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                ImmutableMap immutableMapA05 = A05(immutableList3);
                                C4GG c4ggA0e2 = C18N.A0e(immutableListBuild3);
                                while (c4ggA0e2.hasNext()) {
                                    LiveLocationSharer liveLocationSharer5 = (LiveLocationSharer) c4ggA0e2.next();
                                    String str13 = liveLocationSharer5.A04;
                                    C24750yX.A0C(str13);
                                    if (immutableMapA05.containsKey(str13) && !C24750yX.areEqual(immutableMapA05.get(str13), liveLocationSharer5)) {
                                        builder2.add((Object) str13);
                                    }
                                }
                                c41638JkuA01.A0A = C1C4.A01(builder2);
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                ImmutableMap immutableMapA052 = A05(immutableList3);
                                C4GG c4ggA0e3 = C18N.A0e(immutableListBuild3);
                                while (c4ggA0e3.hasNext()) {
                                    String str14 = ((LiveLocationSharer) c4ggA0e3.next()).A04;
                                    C24750yX.A0C(str14);
                                    if (!immutableMapA052.containsKey(str14)) {
                                        builder3.add((Object) str14);
                                    }
                                }
                                c41638JkuA01.A06 = C1C4.A01(builder3);
                                ImmutableList.Builder builder4 = ImmutableList.builder();
                                ImmutableMap immutableMapA053 = A05(immutableListBuild3);
                                C4GG c4ggA0e4 = C18N.A0e(immutableList3);
                                while (c4ggA0e4.hasNext()) {
                                    String str15 = ((LiveLocationSharer) c4ggA0e4.next()).A04;
                                    C24750yX.A0C(str15);
                                    if (!immutableMapA053.containsKey(str15)) {
                                        builder4.add((Object) str15);
                                    }
                                }
                                c41638JkuA01.A08 = C1C4.A01(builder4);
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 7:
                                Location location8 = obj != null ? (Location) obj : null;
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A04 = location8;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case '\b':
                                C41638Jku c41638JkuA012 = C41844JqP.A01(jap);
                                c41638JkuA012.A03 = (LiveLocationSession) objM410of;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA012), null, false);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case '\t':
                                C41638Jku c41638JkuA013 = C41844JqP.A01(jap);
                                c41638JkuA013.A03 = null;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA013), null, false);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case '\n':
                                japA00 = C41844JqP.A00((LocationSharingPresenterState) jap.A01.A00(jap.A02), (Throwable) objM410of, false);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 11:
                                location = (Location) objM410of;
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A05 = location;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case '\f':
                                japA00 = C41844JqP.A00((LocationSharingPresenterState) jap.A01.A00(jap.A02), null, true);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case '\r':
                                Address address3 = (Address) objM410of;
                                if (address3 == null) {
                                    throw AnonymousClass001.A0L("address must not be null");
                                }
                                c41638JkuA01 = C41844JqP.A01(jap);
                                if (locationSharingPresenterState.A0D) {
                                    address = TextUtils.isEmpty(address3.A01) ? locationSharingPresenterState.A02 : address3;
                                }
                                c41638JkuA01.A02 = address;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 14:
                                ImmutableCollection immutableCollection = (ImmutableCollection) objM410of;
                                c41638JkuA01 = C41844JqP.A01(jap);
                                ImmutableList immutableListCopyOf = immutableCollection != null ? ImmutableList.copyOf((Collection) immutableCollection) : ImmutableList.m410of();
                                c41638JkuA01.A07 = immutableListCopyOf;
                                C2N6.A07(immutableListCopyOf, "pointsOfInterest");
                                c41638JkuA01.A00 = -1;
                                c41638JkuA01.A0D = false;
                                c41638JkuA01.A0B = null;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            case 15:
                                c41638JkuA01 = C41844JqP.A01(jap);
                                location = locationSharingPresenterState.A04;
                                c41638JkuA01.A05 = location;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                            default:
                                c41638JkuA01 = C41844JqP.A01(jap);
                                c41638JkuA01.A0D = true;
                                c41638JkuA01.A00 = -1;
                                c41638JkuA01.A0B = null;
                                japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                                if (!japA00.equals(abstractC37745Hvx.A02)) {
                                }
                                while (r2.hasNext()) {
                                }
                                return;
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case -2044189691:
                    if (str.equals("LOADED")) {
                        c = 1;
                        Address address4 = null;
                        address4 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case -1964292889:
                    break;
                case -1743906225:
                    break;
                case -1148781180:
                    break;
                case -1130840262:
                    if (str.equals("PIN_ADDRESS_SHARED")) {
                        c = 5;
                        Address address42 = null;
                        address42 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case -882097764:
                    break;
                case -790629321:
                    if (str.equals("CURRENT_LOCATION_UPDATED")) {
                        c = 7;
                        Address address422 = null;
                        address422 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case -70865718:
                    if (str.equals("LIVE_LOCATION_STARTED")) {
                        c = '\b';
                        Address address4222 = null;
                        address4222 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case -57999850:
                    if (str.equals("LIVE_LOCATION_STOPPED")) {
                        c = '\t';
                        Address address42222 = null;
                        address42222 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case 66247144:
                    break;
                case 657651152:
                    break;
                case 1054633244:
                    if (str.equals("LOADING")) {
                        c = '\f';
                        Address address422222 = null;
                        address422222 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case 1310009446:
                    if (str.equals("PIN_ADDRESS_UPDATED")) {
                        c = '\r';
                        Address address4222222 = null;
                        address4222222 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case 1629737106:
                    if (str.equals("POINTS_OF_INTEREST_UPDATED")) {
                        c = 14;
                        Address address42222222 = null;
                        address42222222 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case 1991226199:
                    break;
                case 2037425915:
                    if (str.equals("PIN_DRAGGING_STARTED")) {
                        c = 16;
                        Address address422222222 = null;
                        address422222222 = null;
                        switch (c) {
                        }
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                case 2050291783:
                    if (str.equals("PIN_DRAGGING_STOPPED")) {
                        c41638JkuA01 = C41844JqP.A01(jap);
                        c41638JkuA01.A0D = false;
                        japA00 = C41844JqP.A00(new LocationSharingPresenterState(c41638JkuA01), jap.A03, jap.A04);
                        if (!japA00.equals(abstractC37745Hvx.A02)) {
                        }
                        while (r2.hasNext()) {
                        }
                        return;
                    }
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
                default:
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(897), str));
            }
        }
    }

    public void A08() {
        A0A("detach", new Object[0]);
        if (super.A01) {
            this.A00.A03();
        }
        this.A02 = null;
        super.A01 = false;
    }

    public void A09(Bundle bundle) {
        JAP jap;
        Parcelable parcelable;
        super.A01 = true;
        A0A("attach", new Object[0]);
        if (bundle == null || (parcelable = bundle.getParcelable("location_sharing_presenter_state")) == null) {
            jap = null;
        } else {
            C37740Hvs c37740Hvs = C37744Hvw.A0Q;
            jap = new JAP();
            jap.A04 = false;
            jap.A03 = null;
            jap.A00 = 0;
            jap.A02 = parcelable;
            jap.A01 = c37740Hvs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        A0A("restored_state=%s", jap);
        if (jap == null) {
            C37744Hvw c37744Hvw = (C37744Hvw) this;
            C41638Jku c41638Jku = new C41638Jku();
            c41638Jku.A01 = System.currentTimeMillis();
            c41638Jku.A0D = false;
            String str = c37744Hvw.A0O;
            c41638Jku.A0C = str;
            C2N6.A07(str, "userId");
            c41638Jku.A04 = c37744Hvw.A0D.A00("LocationSharingPresenter");
            LocationSharingPresenterState locationSharingPresenterState = new LocationSharingPresenterState(c41638Jku);
            C37740Hvs c37740Hvs2 = C37744Hvw.A0Q;
            jap = new JAP();
            jap.A04 = false;
            jap.A03 = null;
            jap.A00 = 0;
            jap.A02 = locationSharingPresenterState;
            jap.A01 = c37740Hvs2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A02 = jap;
        this.A00.A04();
    }

    public final void A0A(String str, Object... objArr) {
        A06(EnumC39814IvL.DEBUG, this, str, null, objArr);
    }
}
