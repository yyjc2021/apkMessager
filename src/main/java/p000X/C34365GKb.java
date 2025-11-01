package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageViewerContent;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.GKb */
/* loaded from: classes7.dex */
public final class C34365GKb {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C30213EDi A04;
    public ThreadKey A05;
    public MontageCard A06;
    public C145666r4 A07;
    public EnumC143056mU A08;
    public AbstractC30342EIz A09;
    public NavigationTrigger A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public List A0K;
    public List A0L;
    public List A0M;
    public boolean A0N;

    /* JADX WARN: Removed duplicated region for block: B:77:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a2 A[PHI: r0
      0x00a2: PHI (r0v34 X.EIz) = (r0v33 X.EIz), (r0v41 X.EIz) binds: [B:79:0x008f, B:82:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MontageViewerFragment A00(Context context, C34365GKb c34365GKb) {
        Bundle bundleA0G;
        List listM411of;
        String str;
        String str2;
        String str3;
        String str4;
        NavigationTrigger navigationTrigger;
        String str5;
        boolean zBooleanValue;
        C30213EDi c30213EDi;
        AbstractC30342EIz f1v;
        String str6;
        String str7;
        String str8;
        Bundle bundle;
        List list = c34365GKb.A0M;
        if (list == null || list.isEmpty()) {
            List list2 = c34365GKb.A0L;
            if (list2 == null || list2.isEmpty()) {
                List list3 = c34365GKb.A0K;
                if (list3 != null && !list3.isEmpty()) {
                    c34365GKb.A0I = String.valueOf(c34365GKb.A0K.get(c34365GKb.A01));
                    List list4 = c34365GKb.A0K;
                    EnumC143056mU enumC143056mU = c34365GKb.A08;
                    str = c34365GKb.A0B;
                    bundleA0G = C18N.A0G();
                    bundleA0G.putStringArrayList("bucket_ids", AnonymousClass001.A0v(list4));
                    bundleA0G.putSerializable("launch_source", enumC143056mU);
                    bundleA0G.putBoolean("had_unread_messages", true);
                    str2 = "add_yours_prompt_id";
                    bundleA0G.putString(str2, str);
                    MontageViewerFragment montageViewerFragment = new MontageViewerFragment();
                    montageViewerFragment.setArguments(bundleA0G);
                    c30213EDi = c34365GKb.A04;
                    if (c30213EDi != null) {
                    }
                    f1v = c34365GKb.A09;
                    if (f1v != null) {
                    }
                    str6 = c34365GKb.A0D;
                    if (str6 != null) {
                    }
                    if (c34365GKb.A0N) {
                    }
                    str7 = c34365GKb.A0C;
                    if (str7 != null) {
                    }
                    str8 = c34365GKb.A0H;
                    if (str8 != null) {
                        bundle.putString("reshare_resharer_id", str8);
                    }
                    return montageViewerFragment;
                }
                String str9 = c34365GKb.A0E;
                if (str9 == null || context == null) {
                    MontageCard montageCard = c34365GKb.A06;
                    if (montageCard != null) {
                        c34365GKb.A0I = String.valueOf(montageCard.A03);
                        EnumC143056mU enumC143056mU2 = c34365GKb.A08;
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("archived_card", montageCard);
                        bundleA0G.putSerializable("launch_source", enumC143056mU2);
                        MontageViewerFragment montageViewerFragment2 = new MontageViewerFragment();
                        montageViewerFragment2.setArguments(bundleA0G);
                        c30213EDi = c34365GKb.A04;
                        if (c30213EDi != null) {
                            montageViewerFragment2.A0C = c30213EDi;
                        }
                        f1v = c34365GKb.A09;
                        if (f1v != null) {
                            montageViewerFragment2.A0L = f1v;
                        } else if (c34365GKb.A05 != null) {
                            f1v = new F1V(c34365GKb.A05, c34365GKb.A03.get(), 0);
                            montageViewerFragment2.A0L = f1v;
                        }
                        str6 = c34365GKb.A0D;
                        if (str6 != null) {
                            montageViewerFragment2.A0e = str6;
                        }
                        if (c34365GKb.A0N) {
                            montageViewerFragment2.A0q = true;
                        }
                        str7 = c34365GKb.A0C;
                        if (str7 != null) {
                            montageViewerFragment2.A0d = str7;
                        }
                        str8 = c34365GKb.A0H;
                        if (str8 != null && (bundle = montageViewerFragment2.mArguments) != null) {
                            bundle.putString("reshare_resharer_id", str8);
                        }
                        return montageViewerFragment2;
                    }
                } else {
                    MontageCard montageCardA00 = C145666r4.A00(c34365GKb.A02, str9);
                    if (montageCardA00 != null) {
                        MontageBucketPreview montageBucketPreviewA01 = MontageBucketPreview.A0H.A01(montageCardA00, null, 1, true, false);
                        c34365GKb.A0I = String.valueOf(montageBucketPreviewA01.A03.A00);
                        listM411of = ImmutableList.m411of((Object) montageBucketPreviewA01);
                    }
                }
                return null;
            }
            c34365GKb.A0I = String.valueOf(((MontageBucketPreview) c34365GKb.A0L.get(c34365GKb.A01)).A03.A00);
            listM411of = c34365GKb.A0L;
            int i = c34365GKb.A01;
            EnumC143056mU enumC143056mU3 = c34365GKb.A08;
            str3 = c34365GKb.A0J;
            str4 = c34365GKb.A0F;
            str = c34365GKb.A0G;
            navigationTrigger = c34365GKb.A0A;
            Preconditions.checkElementIndex(i, listM411of.size());
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) listM411of.get(i);
            bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArrayList("thread_infos", AnonymousClass001.A0v(listM411of));
            bundleA0G.putInt("starting_index", i);
            bundleA0G.putSerializable("launch_source", enumC143056mU3);
            str5 = "had_unread_messages";
            zBooleanValue = montageBucketPreview.A0B;
        } else {
            MontageBucketPreview montageBucketPreview2 = ((MontageViewerContent) c34365GKb.A0M.get(0)).A01;
            if (montageBucketPreview2 != null) {
                c34365GKb.A0I = String.valueOf(montageBucketPreview2.A03.A00);
            }
            int i2 = c34365GKb.A00;
            List list5 = c34365GKb.A0M;
            EnumC143056mU enumC143056mU4 = c34365GKb.A08;
            str3 = c34365GKb.A0J;
            str4 = c34365GKb.A0F;
            str = c34365GKb.A0G;
            navigationTrigger = c34365GKb.A0A;
            Preconditions.checkElementIndex(i2, list5.size());
            MontageBucketPreview montageBucketPreview3 = ((MontageViewerContent) list5.get(i2)).A01;
            Boolean boolValueOf = montageBucketPreview3 != null ? Boolean.valueOf(montageBucketPreview3.A0B) : false;
            bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArrayList("montage_viewer_content_infos", AnonymousClass001.A0v(list5));
            bundleA0G.putInt("starting_index", i2);
            bundleA0G.putSerializable("launch_source", enumC143056mU4);
            str5 = "had_unread_messages";
            zBooleanValue = boolValueOf.booleanValue();
        }
        bundleA0G.putBoolean(str5, zBooleanValue);
        bundleA0G.putString("story_id", str3);
        bundleA0G.putString("optimistic_story_id", str4);
        bundleA0G.putParcelable("navigation_trigger", navigationTrigger);
        str2 = TraceFieldType.RequestID;
        bundleA0G.putString(str2, str);
        MontageViewerFragment montageViewerFragment22 = new MontageViewerFragment();
        montageViewerFragment22.setArguments(bundleA0G);
        c30213EDi = c34365GKb.A04;
        if (c30213EDi != null) {
        }
        f1v = c34365GKb.A09;
        if (f1v != null) {
        }
        str6 = c34365GKb.A0D;
        if (str6 != null) {
        }
        if (c34365GKb.A0N) {
        }
        str7 = c34365GKb.A0C;
        if (str7 != null) {
        }
        str8 = c34365GKb.A0H;
        if (str8 != null) {
        }
        return montageViewerFragment22;
    }

    public static void A01(Context context, C0X0 c0x0, C34365GKb c34365GKb, String str) {
        EnumC143056mU enumC143056mU = c34365GKb.A08;
        if (enumC143056mU == EnumC143056mU.A04 || c0x0.A0a("montage_viewer_fragment") == null) {
            MontageViewerFragment montageViewerFragmentA00 = A00(context, c34365GKb);
            if (montageViewerFragmentA00 == null) {
                c34365GKb.A07.A03(c34365GKb.A02, enumC143056mU, c34365GKb.A0I, "Fragment is null for open");
                return;
            }
            String str2 = c34365GKb.A0I;
            if (str2 == null && c34365GKb.A0M == null) {
                c34365GKb.A07.A03(c34365GKb.A02, enumC143056mU, null, "Bucket ID is null for open");
                return;
            }
            int i = c34365GKb.A01;
            FbUserSession fbUserSession = c34365GKb.A02;
            C145666r4.A01(fbUserSession, enumC143056mU, str2);
            C30280EGi c30280EGi = (C30280EGi) C1C7.A04(fbUserSession, 100818);
            synchronized (c30280EGi) {
                if (C30280EGi.A02(c30280EGi, str2)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("markerAnnotateCancel is called with invalid data ");
                    AbstractC30340EIw.A00(c30280EGi, sbA0k, AnonymousClass001.A1T(c30280EGi.A00));
                    C18960nH.A0F("MontageViewerLoadTTRCTracker", sbA0k.toString());
                } else {
                    InterfaceC140006gt interfaceC140006gt = c30280EGi.A00;
                    C24750yX.A0F(interfaceC140006gt);
                    interfaceC140006gt.BiY("bucket_index", i);
                }
            }
            if (str == null) {
                str = "montage_viewer_fragment";
                if (!C0A8.A01(c0x0)) {
                    C18960nH.A0E("montage_viewer_fragment", "Unexpected launch after onSaveInstanceState");
                    return;
                }
            }
            montageViewerFragmentA00.A0x(c0x0, str);
        }
    }

    public void A02(C0X0 c0x0) {
        A01(null, c0x0, this, null);
    }
}
