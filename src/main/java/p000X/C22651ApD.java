package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.ApD */
/* loaded from: classes6.dex */
public final class C22651ApD {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A00(FbUserSession fbUserSession, C22487AmR c22487AmR, MigColorScheme migColorScheme, Integer num, Map map) {
        Object next;
        MontageCard montageCard;
        boolean z;
        MontageCard montageCard2;
        boolean z2;
        boolean z3;
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(migColorScheme);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = c22487AmR.A02;
        String str = c22487AmR.A03;
        AnonymousClass648 anonymousClass648 = (AnonymousClass648) C1C7.A02(null, fbUserSession, 83033);
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 100809);
        if (immutableList.isEmpty()) {
            builder.add((Object) new EGI(EnumC22669ApV.A04, null, null, migColorScheme, num, "", 0, false, false, false));
        } else {
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((MontageBucketPreview) next).A0D) {
                    break;
                }
            }
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) next;
            AbstractC272018e.A05(83179);
            if (!C18N.A1X(C1CO.A03(), 72340842837383125L)) {
                if (montageBucketPreview != null && !montageBucketPreview.A0D) {
                    throw C18N.A0k();
                }
                builder.add((Object) new EGI(EnumC22669ApV.A03, montageBucketPreview, null, migColorScheme, num, "", 0, false, false, false));
            }
            if (montageBucketPreview != null) {
                MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) immutableList.get(0);
                if (montageBucketPreview2 == null) {
                    C24750yX.A0F(montageBucketPreview2);
                }
                C24750yX.A0G(montageBucketPreview2, 0);
                builder.add((Object) new EGI(montageBucketPreview2.A0D ? EnumC22669ApV.A05 : montageBucketPreview2.A0B ? EnumC22669ApV.A07 : EnumC22669ApV.A06, montageBucketPreview2, null, migColorScheme, num, str, 0, false, false, false));
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            boolean zA1S = AnonymousClass001.A1S(montageBucketPreview);
            int size = immutableList.size();
            for (int i = zA1S; i < size; i++) {
                MontageBucketPreview montageBucketPreview3 = (MontageBucketPreview) immutableList.get(i);
                if (montageBucketPreview3.A0B) {
                    arrayListA0t.add(montageBucketPreview3);
                } else {
                    arrayListA0t2.add(montageBucketPreview3);
                }
            }
            Iterator it2 = arrayListA0t.iterator();
            int i2 = zA1S;
            while (it2.hasNext()) {
                MontageBucketPreview montageBucketPreview4 = (MontageBucketPreview) it2.next();
                if (map != null) {
                    Long lValueOf = Long.valueOf(montageBucketPreview4.A03.A00);
                    montageCard2 = map.containsKey(lValueOf) == zA1Z ? (MontageCard) map.get(lValueOf) : null;
                }
                ImmutableList immutableList2 = c22487AmR.A01;
                if (immutableList2 != null) {
                    z2 = immutableList2.contains(montageBucketPreview4.A06) == zA1Z;
                }
                MontageCard montageCard3 = montageBucketPreview4.A04;
                if (montageCard3.A07 != EnumC54922cc.A06 || (Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory())) / Runtime.getRuntime().maxMemory() < 0.0d) {
                    z3 = false;
                } else {
                    int iA08 = C18N.A08(C1CO.A03(), 72623370080028013L);
                    boolean zA1W = AbstractC22357AkI.A1W(anonymousClass648.A00, iA08);
                    if (iA08 == -1 || zA1W) {
                        Map map2 = anonymousClass648.A02;
                        String str2 = montageCard3.A0G;
                        map2.put(str2, Boolean.valueOf(zA1Z));
                        anonymousClass648.A00++;
                        Boolean bool = (Boolean) map2.get(str2);
                        if (bool != null) {
                            z3 = true;
                            if (!bool.booleanValue()) {
                            }
                        }
                    }
                }
                builder.add((Object) new EGI(montageBucketPreview4.A0D ? EnumC22669ApV.A05 : montageBucketPreview4.A0B ? EnumC22669ApV.A07 : EnumC22669ApV.A06, montageBucketPreview4, montageCard2, migColorScheme, num, str, i2, z2, z3, anonymousClass648.A01));
                i2++;
            }
            Iterator it3 = arrayListA0t2.iterator();
            int i3 = i2;
            while (it3.hasNext()) {
                MontageBucketPreview montageBucketPreview5 = (MontageBucketPreview) it3.next();
                if (map != null) {
                    Long lValueOf2 = Long.valueOf(montageBucketPreview5.A03.A00);
                    montageCard = map.containsKey(lValueOf2) == zA1Z ? (MontageCard) map.get(lValueOf2) : null;
                }
                ImmutableList immutableList3 = c22487AmR.A01;
                if (immutableList3 != null) {
                    z = immutableList3.contains(montageBucketPreview5.A06) == zA1Z;
                }
                boolean z4 = anonymousClass648.A01;
                C24750yX.A0G(montageBucketPreview5, 0);
                builder.add((Object) new EGI(montageBucketPreview5.A0D ? EnumC22669ApV.A05 : montageBucketPreview5.A0B ? EnumC22669ApV.A07 : EnumC22669ApV.A06, montageBucketPreview5, montageCard, migColorScheme, num, str, i3, z, false, z4));
                i3++;
            }
        }
        AnonymousClass643 anonymousClass643 = (AnonymousClass643) c29931Lm.get();
        int size2 = anonymousClass648.A02.size();
        synchronized (anonymousClass643) {
            if (AnonymousClass643.A01(anonymousClass643).isMarkerOn(5510782)) {
                AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "number_of_video_tiles", size2);
            } else {
                C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markMontageLoaded called before starting marker");
            }
        }
        return C1C4.A01(builder);
    }
}
