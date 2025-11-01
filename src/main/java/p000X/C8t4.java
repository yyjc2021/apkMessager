package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.8t4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8t4 implements Function {
    public int A00;
    public FbUserSession A01;
    public C113775Vj A02;
    public C199619c7 A03;
    public Map A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029c  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.8s8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.5ha, X.8s8] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.6Do, X.8s8] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ?? c118365ha;
        C5VO c5vo;
        String str;
        String str2;
        int iIntValue;
        String string;
        String str3;
        int iIntValue2;
        BTL btl = (BTL) obj;
        if (btl == null) {
            return null;
        }
        C199619c7 c199619c7 = this.A03;
        C113775Vj c113775Vj = this.A02;
        int i = this.A00;
        Map map = this.A04;
        List<MediaResource> list = (List) btl.A02;
        MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0V(list);
        if (mediaResource == null || (c5vo = mediaResource.A0R) == null) {
            c118365ha = 0;
        } else {
            int iOrdinal = c5vo.ordinal();
            if (iOrdinal == 0 || iOrdinal == 10) {
                c118365ha = new C118365ha();
                ImmutableList.Builder builder = ImmutableList.builder();
                ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                for (MediaResource mediaResource2 : list) {
                    C130776Dg c130776Dg = new C130776Dg();
                    c130776Dg.A0K = mediaResource2.A03();
                    String str4 = mediaResource2.A0y;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    c130776Dg.A0F = str4;
                    c130776Dg.A01 = mediaResource2.A00;
                    c130776Dg.A01(mediaResource2.A0G.toString());
                    c130776Dg.A02 = mediaResource2.A04;
                    Uri uri = mediaResource2.A0F;
                    if (uri != null && (string = uri.toString()) != null) {
                        str5 = string;
                    }
                    c130776Dg.A0H = str5;
                    c130776Dg.A05 = mediaResource2.A05;
                    c130776Dg.A06 = mediaResource2;
                    arrayListA1S.add(new Photo(c130776Dg));
                }
                builder.addAll(arrayListA1S);
                c118365ha.A00 = C1C4.A01(builder);
                C5WY c5wy = C5WY.A00;
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
                Iterator it = list.iterator();
                while (true) {
                    boolean z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer num = ((MediaResource) it.next()).A0g;
                    if (num == null || ((iIntValue = num.intValue()) != 6 && iIntValue != 8)) {
                        z = false;
                    }
                    arrayListA1S2.add(Boolean.valueOf(z));
                }
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(list);
                Iterator it2 = list.iterator();
                while (true) {
                    str = "";
                    if (!it2.hasNext()) {
                        break;
                    }
                    String str6 = ((MediaResource) it2.next()).A0w;
                    if (str6 != null) {
                        str = str6;
                    }
                    arrayListA1S3.add(str);
                }
                ArrayList arrayListA1S4 = AnonymousClass177.A1S(list);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    String str7 = ((MediaResource) it3.next()).A0v;
                    if (str7 == null) {
                        str7 = "";
                    }
                    arrayListA1S4.add(str7);
                }
                ArrayList arrayListA1S5 = AnonymousClass177.A1S(list);
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    String str8 = ((MediaResource) it4.next()).A0j;
                    if (str8 == null) {
                        str8 = "";
                    }
                    arrayListA1S5.add(str8);
                }
                ArrayList arrayListA1S6 = AnonymousClass177.A1S(list);
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    String str9 = ((MediaResource) it5.next()).A0u;
                    if (str9 == null) {
                        str9 = "";
                    }
                    arrayListA1S6.add(str9);
                }
                c118365ha.A01(c5wy, new AIGeneratedMetadata(arrayListA1S2, arrayListA1S3, arrayListA1S4, arrayListA1S5, arrayListA1S6));
                if (list.size() == 1) {
                    String str10 = AbstractC93734aB.A0r(list, 0).A0q;
                    if (str10 == null) {
                        str10 = "";
                    }
                    int iA03 = C18P.A03(AbstractC50895OgZ.A00(C1CO.A03(), str10));
                    WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = AbstractC93734aB.A0r(list, 0).A0c;
                    if (wearablesAttributionMessageMetadata != null && (str2 = wearablesAttributionMessageMetadata.A01) != null) {
                        str = str2;
                    }
                    if (str.length() > 0 || iA03 > 0) {
                        c118365ha.A01(C5WM.A00, new WearablesAttributionMessageMetadata(iA03, str, false));
                    }
                }
                c118365ha.A01(C8t7.A00, new C186248pg(btl.A01, 5));
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entry = (Map.Entry) itA12.next();
                    c118365ha.A01((InterfaceC21907AcR) entry.getKey(), (InterfaceC118405he) entry.getValue());
                }
                c118365ha.A09 = c113775Vj != null ? c113775Vj.A01(i) : null;
            } else if (iOrdinal == 1) {
                MediaResource mediaResourceA0r = AbstractC93734aB.A0r(list, 0);
                c118365ha = new C130846Do();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                String str11 = "";
                long j = mediaResourceA0r.A08;
                String strA02 = mediaResourceA0r.A02();
                if (strA02 == null) {
                    strA02 = "";
                }
                c118365ha.A00 = new VideoAttachment(mediaResourceA0r.A0F, null, mediaResourceA0r, null, strA02, hashSetA0x, mediaResourceA0r.A00, mediaResourceA0r.A04, j, mediaResourceA0r.A07, false, C18O.A1W(mediaResourceA0r.A0Q, EnumC113715Vc.A04), false);
                c118365ha.A09 = c113775Vj != null ? c113775Vj.A01(i) : null;
                Integer num2 = mediaResourceA0r.A0g;
                if (num2 != null && ((iIntValue2 = num2.intValue()) == 6 || iIntValue2 == 8)) {
                    C5WY c5wy2 = C5WY.A00;
                    List listA07 = C24750yX.A07(true);
                    String str12 = mediaResourceA0r.A0w;
                    if (str12 == null) {
                        str12 = "";
                    }
                    List listA072 = C24750yX.A07(str12);
                    String str13 = mediaResourceA0r.A0v;
                    if (str13 == null) {
                        str13 = "";
                    }
                    List listA073 = C24750yX.A07(str13);
                    String str14 = mediaResourceA0r.A0j;
                    if (str14 == null) {
                        str14 = "";
                    }
                    List listA074 = C24750yX.A07(str14);
                    String str15 = mediaResourceA0r.A0u;
                    if (str15 == null) {
                        str15 = "";
                    }
                    c118365ha.A01(c5wy2, new AIGeneratedMetadata(listA07, listA072, listA073, listA074, C24750yX.A07(str15)));
                }
                String str16 = mediaResourceA0r.A0q;
                if (str16 == null) {
                    str16 = "";
                }
                int iA032 = C18P.A03(AbstractC50895OgZ.A00(C1CO.A03(), str16));
                WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata2 = mediaResourceA0r.A0c;
                if (wearablesAttributionMessageMetadata2 != null && (str3 = wearablesAttributionMessageMetadata2.A01) != null) {
                    str11 = str3;
                }
                if (str11.length() > 0 || iA032 > 0) {
                    c118365ha.A01(C5WM.A00, new WearablesAttributionMessageMetadata(iA032, str11, false));
                }
                Iterator itA122 = AnonymousClass001.A12(map);
                while (itA122.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA122);
                    c118365ha.A01((InterfaceC21907AcR) entryA13.getKey(), (InterfaceC118405he) entryA13.getValue());
                }
            }
        }
        String str17 = btl.A00;
        C137236bs c137236bs = c199619c7.A00;
        C24750yX.A0G(c137236bs, 0);
        C9WI c9wi = new C9WI();
        c9wi.A01(C18P.A06(str17));
        AbstractC167517se.A02(c137236bs, new C1516773u(c9wi));
        if (c118365ha == 0) {
            return null;
        }
        c118365ha.A0A = str17;
        return c118365ha;
    }
}
