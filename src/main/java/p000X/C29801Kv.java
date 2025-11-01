package p000X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PerformanceHintManager;
import android.os.Process;
import android.util.SparseArray;
import android.util.Xml;
import android.view.Display;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileboost.apps.common.AppStatusListener;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Kv */
/* loaded from: classes2.dex */
public final class C29801Kv {
    public Context A00;
    public final C1KL A01;

    public C29801Kv(Context context, C1KL c1kl) {
        this.A01 = c1kl;
        Context applicationContext = context.getApplicationContext();
        this.A00 = applicationContext;
        C29771Ks c29771Ks = c1kl.A0A;
        if (c29771Ks.A09 || !c29771Ks.A04.A00()) {
            return;
        }
        c29771Ks.A03.A00().postDelayed(new Runnable() { // from class: X.1Kw
            public static final String __redex_internal_original_name = "MobileBoostInitializer$$ExternalSyntheticLambda0";
            public final /* synthetic */ Context A00;
            public final /* synthetic */ C29771Ks A01;

            public /* synthetic */ RunnableC29811Kw(Context applicationContext2, C29771Ks c29771Ks2) {
                c29771Ks = c29771Ks2;
                context = applicationContext2;
            }

            public static String A00(Exception exc, JSONObject jSONObject) {
                String strA0h;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("optimization");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optJSONObject("type") == null) {
                    strA0h = "Unknown Optimization";
                } else {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.optJSONObject("type").keys();
                    while (true) {
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        strA0h = AnonymousClass001.A0h(itKeys);
                        if (jSONObjectOptJSONObject.optJSONObject("type").optJSONObject(strA0h) != null) {
                            if (strA0h == null || strA0h.isEmpty()) {
                                break;
                            }
                        }
                    }
                    strA0h = "Unknown Optimization";
                }
                return AbstractC10760Rg.A0k(strA0h, ": ", exc.getMessage() != null ? exc.getMessage() : " Unknown format");
            }

            /* JADX WARN: Code restructure failed: missing block: B:1105:0x04cd, code lost:
            
                continue;
             */
            /* JADX WARN: Code restructure failed: missing block: B:1106:0x04cd, code lost:
            
                continue;
             */
            /* JADX WARN: Code restructure failed: missing block: B:1107:0x04cd, code lost:
            
                continue;
             */
            /* JADX WARN: Code restructure failed: missing block: B:1108:0x04cd, code lost:
            
                continue;
             */
            /* JADX WARN: Code restructure failed: missing block: B:760:0x0465, code lost:
            
                if (r12 == (-1)) goto L1105;
             */
            /* JADX WARN: Code restructure failed: missing block: B:761:0x0467, code lost:
            
                r8 = r6.A00(r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:762:0x046b, code lost:
            
                if (r8 == null) goto L1106;
             */
            /* JADX WARN: Code restructure failed: missing block: B:764:0x046f, code lost:
            
                if (r8 == p000X.C1MH.A00) goto L1107;
             */
            /* JADX WARN: Code restructure failed: missing block: B:765:0x0471, code lost:
            
                r14 = r1.optJSONArray("blacklistedInstanceKeys");
                r8 = new java.util.HashSet();
                r1 = 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:766:0x047d, code lost:
            
                if (r14 == null) goto L771;
             */
            /* JADX WARN: Code restructure failed: missing block: B:767:0x047f, code lost:
            
                r20 = r14.length();
             */
            /* JADX WARN: Code restructure failed: missing block: B:769:0x0485, code lost:
            
                if (r1 >= r20) goto L1110;
             */
            /* JADX WARN: Code restructure failed: missing block: B:770:0x0487, code lost:
            
                p000X.AnonymousClass001.A1J(r8, r14.getInt(r1));
                r1 = r1 + 1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:771:0x0491, code lost:
            
                r14 = r15.optJSONObject(p000X.C1M8.A00(r12));
             */
            /* JADX WARN: Code restructure failed: missing block: B:772:0x0499, code lost:
            
                if (r14 == null) goto L1108;
             */
            /* JADX WARN: Code restructure failed: missing block: B:773:0x049b, code lost:
            
                r1 = r6.A00(r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:774:0x049f, code lost:
            
                if (r1 != null) goto L776;
             */
            /* JADX WARN: Code restructure failed: missing block: B:775:0x04a1, code lost:
            
                r14 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:776:0x04a3, code lost:
            
                r14 = r1.A02(r14, r21);
             */
            /* JADX WARN: Code restructure failed: missing block: B:777:0x04a9, code lost:
            
                r1 = new p000X.C1M8(r14, r12, r21);
                r1.A02 = r8;
                r8 = r1.A04;
             */
            /* JADX WARN: Code restructure failed: missing block: B:778:0x04b8, code lost:
            
                if (r11.get(r8) != null) goto L780;
             */
            /* JADX WARN: Code restructure failed: missing block: B:779:0x04ba, code lost:
            
                r11.put(r8, new java.util.ArrayList());
             */
            /* JADX WARN: Code restructure failed: missing block: B:780:0x04c2, code lost:
            
                r0 = r11.get(r8);
             */
            /* JADX WARN: Code restructure failed: missing block: B:781:0x04c6, code lost:
            
                if (r0 == null) goto L1102;
             */
            /* JADX WARN: Code restructure failed: missing block: B:782:0x04c8, code lost:
            
                ((java.util.List) r0).add(r1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:784:0x04d1, code lost:
            
                com.google.common.base.Preconditions.checkNotNull(r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:785:0x04d8, code lost:
            
                throw p000X.C0RU.createAndThrow();
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:1000:0x0990 A[Catch: all -> 0x0a1b, TRY_LEAVE, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:1003:0x09ab A[Catch: all -> 0x0a23, LOOP:24: B:1002:0x09a9->B:1003:0x09ab, LOOP_END, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:1006:0x09c0 A[Catch: all -> 0x0a23, LOOP:25: B:1005:0x09be->B:1006:0x09c0, LOOP_END, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:1009:0x09cb A[Catch: all -> 0x0a23, LOOP:26: B:1008:0x09c9->B:1009:0x09cb, LOOP_END, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:1013:0x09e7 A[Catch: all -> 0x0a23, LOOP:27: B:1011:0x09e1->B:1013:0x09e7, LOOP_END, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:1016:0x0a0b A[Catch: all -> 0x0a23, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:1032:0x0a3d A[Catch: all -> 0x0a88, TryCatch #10 {, blocks: (B:582:0x0022, B:584:0x0026, B:586:0x0030, B:587:0x0041, B:588:0x0058, B:595:0x0075, B:596:0x0076, B:598:0x007c, B:599:0x008f, B:601:0x0097, B:603:0x00cf, B:604:0x00d3, B:607:0x00fa, B:608:0x0107, B:609:0x016a, B:611:0x0170, B:612:0x017c, B:614:0x0182, B:1029:0x0a2a, B:605:0x00f5, B:619:0x0188, B:620:0x018a, B:624:0x019f, B:627:0x01a3, B:629:0x01b1, B:631:0x01b5, B:639:0x01f5, B:633:0x01b7, B:638:0x01e1, B:643:0x01fc, B:645:0x0202, B:646:0x0208, B:1030:0x0a2b, B:1032:0x0a3d, B:1033:0x0a59, B:1035:0x0a6f, B:1036:0x0a7a, B:1038:0x0a80, B:1039:0x0a86, B:634:0x01cf, B:636:0x01d5), top: B:1061:0x0022, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:1035:0x0a6f A[Catch: all -> 0x0a88, TryCatch #10 {, blocks: (B:582:0x0022, B:584:0x0026, B:586:0x0030, B:587:0x0041, B:588:0x0058, B:595:0x0075, B:596:0x0076, B:598:0x007c, B:599:0x008f, B:601:0x0097, B:603:0x00cf, B:604:0x00d3, B:607:0x00fa, B:608:0x0107, B:609:0x016a, B:611:0x0170, B:612:0x017c, B:614:0x0182, B:1029:0x0a2a, B:605:0x00f5, B:619:0x0188, B:620:0x018a, B:624:0x019f, B:627:0x01a3, B:629:0x01b1, B:631:0x01b5, B:639:0x01f5, B:633:0x01b7, B:638:0x01e1, B:643:0x01fc, B:645:0x0202, B:646:0x0208, B:1030:0x0a2b, B:1032:0x0a3d, B:1033:0x0a59, B:1035:0x0a6f, B:1036:0x0a7a, B:1038:0x0a80, B:1039:0x0a86, B:634:0x01cf, B:636:0x01d5), top: B:1061:0x0022, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:1038:0x0a80 A[Catch: all -> 0x0a88, TryCatch #10 {, blocks: (B:582:0x0022, B:584:0x0026, B:586:0x0030, B:587:0x0041, B:588:0x0058, B:595:0x0075, B:596:0x0076, B:598:0x007c, B:599:0x008f, B:601:0x0097, B:603:0x00cf, B:604:0x00d3, B:607:0x00fa, B:608:0x0107, B:609:0x016a, B:611:0x0170, B:612:0x017c, B:614:0x0182, B:1029:0x0a2a, B:605:0x00f5, B:619:0x0188, B:620:0x018a, B:624:0x019f, B:627:0x01a3, B:629:0x01b1, B:631:0x01b5, B:639:0x01f5, B:633:0x01b7, B:638:0x01e1, B:643:0x01fc, B:645:0x0202, B:646:0x0208, B:1030:0x0a2b, B:1032:0x0a3d, B:1033:0x0a59, B:1035:0x0a6f, B:1036:0x0a7a, B:1038:0x0a80, B:1039:0x0a86, B:634:0x01cf, B:636:0x01d5), top: B:1061:0x0022, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:880:0x0689 A[Catch: all -> 0x0a23, PHI: r6 r8 r9 r27 r28
              0x0689: PHI (r6v7 int) = (r6v5 int), (r6v11 int) binds: [B:879:0x0687, B:850:0x0611] A[DONT_GENERATE, DONT_INLINE]
              0x0689: PHI (r8v19 int) = (r8v16 int), (r8v35 int) binds: [B:879:0x0687, B:850:0x0611] A[DONT_GENERATE, DONT_INLINE]
              0x0689: PHI (r9v18 int) = (r9v14 int), (r9v29 int) binds: [B:879:0x0687, B:850:0x0611] A[DONT_GENERATE, DONT_INLINE]
              0x0689: PHI (r27v6 X.1Mg) = (r27v5 X.1Mg), (r27v7 X.1Mg) binds: [B:879:0x0687, B:850:0x0611] A[DONT_GENERATE, DONT_INLINE]
              0x0689: PHI (r28v4 boolean) = (r28v2 boolean), (r28v7 boolean) binds: [B:879:0x0687, B:850:0x0611] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:883:0x0697 A[Catch: all -> 0x0a23, LOOP:5: B:881:0x0691->B:883:0x0697, LOOP_END, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:885:0x06ab A[Catch: all -> 0x0a23, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:907:0x0709 A[Catch: all -> 0x0a23, TryCatch #2 {all -> 0x0a23, blocks: (B:648:0x020c, B:650:0x0210, B:652:0x0216, B:653:0x0229, B:655:0x0235, B:657:0x024f, B:658:0x0253, B:660:0x0281, B:662:0x028a, B:663:0x0296, B:665:0x02a2, B:668:0x02af, B:670:0x02c4, B:672:0x02ca, B:673:0x02cc, B:675:0x02d4, B:677:0x02da, B:678:0x02dc, B:680:0x02e4, B:682:0x02ea, B:683:0x02ec, B:685:0x02f4, B:687:0x02fa, B:688:0x02fc, B:690:0x0304, B:692:0x030a, B:693:0x030c, B:695:0x0314, B:697:0x031a, B:698:0x031c, B:700:0x0324, B:702:0x032a, B:703:0x032c, B:705:0x0332, B:706:0x033a, B:708:0x0340, B:712:0x0355, B:713:0x035c, B:714:0x035d, B:715:0x0364, B:716:0x0365, B:717:0x036c, B:718:0x036d, B:719:0x0374, B:720:0x0375, B:721:0x037c, B:722:0x037d, B:723:0x0384, B:724:0x0385, B:725:0x038c, B:726:0x038d, B:727:0x0394, B:709:0x034d, B:728:0x0395, B:729:0x039a, B:730:0x03b0, B:732:0x03b4, B:733:0x03b8, B:735:0x03dc, B:840:0x05f1, B:841:0x05f7, B:842:0x05fd, B:847:0x0607, B:849:0x060d, B:850:0x0611, B:880:0x0689, B:881:0x0691, B:883:0x0697, B:885:0x06ab, B:886:0x06b6, B:888:0x06c0, B:890:0x06c8, B:892:0x06d0, B:894:0x06d6, B:896:0x06de, B:898:0x06e2, B:899:0x06e6, B:901:0x06ec, B:902:0x06fc, B:905:0x0701, B:907:0x0709, B:909:0x071d, B:910:0x0725, B:912:0x0729, B:913:0x072f, B:851:0x0643, B:878:0x067c, B:877:0x067a, B:738:0x03ef, B:740:0x0406, B:742:0x040c, B:744:0x0412, B:745:0x0417, B:748:0x0420, B:749:0x042e, B:752:0x0437, B:753:0x0452, B:761:0x0467, B:763:0x046d, B:765:0x0471, B:767:0x047f, B:770:0x0487, B:771:0x0491, B:773:0x049b, B:777:0x04a9, B:779:0x04ba, B:780:0x04c2, B:782:0x04c8, B:784:0x04d1, B:785:0x04d8, B:776:0x04a3, B:783:0x04cd, B:756:0x045f, B:788:0x04ea, B:787:0x04da, B:838:0x05e1, B:865:0x065c, B:866:0x0666, B:790:0x04f2, B:791:0x04f7, B:794:0x0506, B:795:0x050c, B:796:0x0535, B:804:0x054a, B:806:0x0550, B:808:0x0554, B:810:0x0561, B:813:0x0569, B:814:0x0573, B:816:0x057d, B:820:0x0589, B:822:0x0598, B:823:0x059f, B:819:0x0585, B:837:0x05dd, B:799:0x0542, B:825:0x05ad, B:827:0x05b5, B:829:0x05bd, B:830:0x05c1, B:831:0x05c5, B:832:0x05ca, B:833:0x05cb, B:834:0x05d2, B:836:0x05d8, B:863:0x0651, B:868:0x0668, B:869:0x0671, B:736:0x03ea, B:661:0x0287, B:914:0x0732, B:1001:0x0995, B:1003:0x09ab, B:1004:0x09b4, B:1006:0x09c0, B:1009:0x09cb, B:1010:0x09d7, B:1011:0x09e1, B:1013:0x09e7, B:1014:0x09f6, B:1016:0x0a0b, B:1018:0x0a0f, B:1020:0x0a1c, B:1021:0x0a22, B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1049:0x020c, inners: #13, #19 }] */
            /* JADX WARN: Removed duplicated region for block: B:918:0x0752 A[Catch: all -> 0x0a1b, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:921:0x0770 A[Catch: all -> 0x0a1b, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:922:0x0780 A[Catch: all -> 0x0a1b, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:935:0x07c9 A[Catch: all -> 0x0a1b, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:939:0x0830 A[Catch: all -> 0x0a1b, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:997:0x096e A[Catch: all -> 0x0a1b, TryCatch #19 {all -> 0x0a1b, blocks: (B:916:0x074e, B:918:0x0752, B:919:0x0756, B:921:0x0770, B:924:0x0785, B:930:0x07af, B:932:0x07b5, B:927:0x079c, B:933:0x07b8, B:935:0x07c9, B:936:0x07f2, B:937:0x082a, B:939:0x0830, B:941:0x083c, B:942:0x0840, B:944:0x0846, B:945:0x0864, B:947:0x086a, B:948:0x086e, B:950:0x0874, B:951:0x0884, B:953:0x088a, B:954:0x088e, B:956:0x0894, B:957:0x08a3, B:959:0x08b4, B:961:0x08c8, B:964:0x08cf, B:967:0x08d7, B:968:0x08db, B:970:0x08e1, B:971:0x08e9, B:973:0x08ef, B:974:0x08f3, B:976:0x08f9, B:977:0x0909, B:979:0x090f, B:980:0x0913, B:982:0x0919, B:983:0x0929, B:985:0x092f, B:986:0x0933, B:988:0x0939, B:989:0x0943, B:991:0x0949, B:992:0x094d, B:994:0x0953, B:995:0x095d, B:997:0x096e, B:998:0x0975, B:1000:0x0990, B:922:0x0780), top: B:1071:0x074e, outer: #2 }] */
            /* JADX WARN: Type inference failed for: r10v3, types: [X.0NH] */
            /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Exception] */
            /* JADX WARN: Type inference failed for: r11v18, types: [X.3m9] */
            /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Exception] */
            /* JADX WARN: Type inference failed for: r11v20, types: [X.3m9] */
            /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.Exception] */
            /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Exception] */
            /* JADX WARN: Type inference failed for: r11v4, types: [X.3m9] */
            /* JADX WARN: Type inference failed for: r11v5 */
            /* JADX WARN: Type inference failed for: r11v6 */
            /* JADX WARN: Type inference failed for: r11v7 */
            /* JADX WARN: Type inference failed for: r11v8, types: [X.3m9] */
            /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Throwable] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SparseArray sparseArray;
                int size;
                int[] iArr;
                C1KW c1kw;
                int size2;
                int i;
                int i2;
                Iterator it;
                C1M9 c1m9;
                long j;
                int size3;
                int size4;
                int i3;
                C1M9 c1m92;
                Iterator it2;
                List<C1M8> list;
                C4Ki c4KiA00;
                SparseArray sparseArray2;
                JSONObject jSONObject;
                C4Ki c4KiA002;
                C30121Mg c30121Mg;
                JSONArray jSONArrayOptJSONArray;
                C29771Ks c29771Ks2 = c29771Ks;
                Context context2 = context;
                if (c29771Ks2.A09) {
                    return;
                }
                C1KO c1ko = c29771Ks2.A04;
                if (c1ko.A00()) {
                    if (c1ko.A01()) {
                        c29771Ks2.A07.A00 = true;
                    }
                    synchronized (c29771Ks2) {
                        if (!c29771Ks2.A09) {
                            C29781Kt c29781Kt = c29771Ks2.A02;
                            C1KS c1ks = c29781Kt.A07;
                            if (c1ks.A00) {
                                C1M9 c1m93 = new C1M9(null, 5, false);
                                c1m93.A02("event", "init_framework");
                                c29781Kt.A02 = c1m93;
                            }
                            c29771Ks2.A09 = true;
                            C1KU c1ku = c29771Ks2.A06;
                            C1KR c1kr = c29771Ks2.A03;
                            Handler handlerA00 = c1kr.A00();
                            Looper looper = handlerA00.getLooper();
                            synchronized (C1L0.class) {
                                try {
                                    if (C1L0.A01 == null) {
                                        C1KS c1ksA00 = C1KS.A00();
                                        C1L2 c1l2 = C1L2.A01;
                                        if (c1l2 == null) {
                                            c1l2 = new C1L2(c1ksA00);
                                            C1L2.A01 = c1l2;
                                        }
                                        C1L0.A01 = new C1L0(looper, c1l2, c1ku);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (c1ks.A00) {
                                C1M9 c1m94 = new C1M9(null, 15, false);
                                c1m94.A02("event", "init_all_boosters");
                                c29781Kt.A00 = c1m94;
                            }
                            C1KL c1kl2 = c29771Ks2.A05;
                            C1KP c1kp = c1kl2.A0D;
                            if (!c1kp.A00) {
                                c1kp.A00 = true;
                                ArrayList arrayList = new ArrayList();
                                C1L5 c1l5 = new C1L5();
                                C4Ki c4Ki = c1l5.A03;
                                C24750yX.A0C(c4Ki);
                                arrayList.add(c4Ki);
                                C4Ki c4Ki2 = c1l5.A04;
                                C24750yX.A0C(c4Ki2);
                                arrayList.add(c4Ki2);
                                arrayList.add(new C1LF());
                                arrayList.add(new C1LH());
                                arrayList.add(new C29991Ls());
                                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA00);
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                FbUserSession fbUserSession = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                if (mobileConfigUnsafeContext.Ac4(36312251975930563L)) {
                                    mobileConfigUnsafeContext.AxI(36593726952703734L);
                                    C273418w.A0G(c1kp.A03);
                                }
                                C30011Lu c30011Lu = new C30011Lu();
                                c30011Lu.A00 = (C30021Lv) c1kp.A03.A00.get();
                                arrayList.add(c30011Lu);
                                C0M4 c0m4 = c1kp.A01;
                                arrayList.add(new C4Ki((Context) c0m4.get()) { // from class: X.1Lw
                                    public final Context A00;

                                    public C1Lw(Context context3) {
                                        this.A00 = context3;
                                    }

                                    @Override // p000X.C4Ki
                                    public int A00() {
                                        return 3;
                                    }

                                    @Override // p000X.C4Ki
                                    public C48K A01(C1MI c1mi, int i4) {
                                        Context context3 = this.A00;
                                        C56576SIn c56576SIn = new C56576SIn(c1mi != null ? c1mi.A00 : 5000);
                                        if (C56576SIn.A00.compareAndSet(false, true)) {
                                            TKd.A00.setUpHook(context3, null);
                                            C71163Pb[] c71163PbArr = TKd.A02;
                                            C71163Pb c71163Pb = c71163PbArr[5];
                                            if (c71163Pb == null) {
                                                c71163Pb = new C71163Pb();
                                                c71163PbArr[5] = c71163Pb;
                                            }
                                            c71163Pb.A00 = true;
                                            c71163Pb.A01 = true;
                                            c71163Pb.A02 = true;
                                        }
                                        return c56576SIn;
                                    }

                                    @Override // p000X.C4Ki
                                    public C1MI A02(JSONObject jSONObject2, int i4) {
                                        int iOptInt = jSONObject2.optInt("timeoutInMillis");
                                        C1MI c1mi = new C1MI();
                                        c1mi.A00 = iOptInt;
                                        return c1mi;
                                    }
                                });
                                arrayList.add(new C30031Lx());
                                arrayList.add(new C4Ki((C30041Ly) c1kp.A02.A00.get()) { // from class: X.1M4
                                    public final C30041Ly A00;

                                    public C1M4(C30041Ly c30041Ly) {
                                        this.A00 = c30041Ly;
                                    }

                                    @Override // p000X.C4Ki
                                    public int A00() {
                                        return 15;
                                    }

                                    @Override // p000X.C4Ki
                                    public C48K A01(C1MI c1mi, int i4) {
                                        C30041Ly c30041Ly = this.A00;
                                        if (c30041Ly == null) {
                                            return C1L8.A00;
                                        }
                                        C34F c34f = new C34F(c1mi != null ? c1mi.A00 : 5000);
                                        c34f.A00 = c30041Ly;
                                        c34f.A01 = AnonymousClass001.A0S();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        return c34f;
                                    }

                                    @Override // p000X.C4Ki
                                    public C1MI A02(JSONObject jSONObject2, int i4) {
                                        int iOptInt = jSONObject2.optInt("timeoutInMillis");
                                        C1MI c1mi = new C1MI();
                                        c1mi.A00 = iOptInt;
                                        return c1mi;
                                    }
                                });
                                arrayList.add(new C1M5());
                                arrayList.add(new C1M6());
                                Object obj = c0m4.get();
                                C24750yX.A0C(obj);
                                arrayList.add(new C4Ki((Context) obj) { // from class: X.1M7
                                    public final Context A00;

                                    public C1M7(Context context3) {
                                        C24750yX.A0G(context3, 1);
                                        this.A00 = context3;
                                    }

                                    @Override // p000X.C4Ki
                                    public int A00() {
                                        return 28;
                                    }

                                    @Override // p000X.C4Ki
                                    public C48K A01(C1MI c1mi, int i4) {
                                        Object systemService;
                                        if (Build.VERSION.SDK_INT >= 31 && (systemService = this.A00.getSystemService("performance_hint")) != null) {
                                            return new C48K((PerformanceHintManager) systemService, c1mi) { // from class: X.34H
                                                public long A00;
                                                public PerformanceHintManager.Session A01;
                                                public final PerformanceHintManager A02;
                                                public final C1MI A03;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(c1mi != null ? c1mi.A00 : 5000);
                                                    C24750yX.A0G(performanceHintManager, 1);
                                                    this.A02 = performanceHintManager;
                                                    this.A03 = c1mi;
                                                }

                                                @Override // p000X.C48K
                                                public int A02() {
                                                    return 28;
                                                }

                                                @Override // p000X.C48K
                                                public void A05() {
                                                    PerformanceHintManager.Session session = this.A01;
                                                    if (session != null) {
                                                        session.reportActualWorkDuration(System.nanoTime() - this.A00);
                                                    }
                                                    PerformanceHintManager.Session session2 = this.A01;
                                                    if (session2 != null) {
                                                        session2.close();
                                                    }
                                                    if (this.A01 != null) {
                                                        this.A01 = null;
                                                    }
                                                }

                                                @Override // p000X.C48K
                                                public boolean A06() {
                                                    if (this.A01 != null) {
                                                        A05();
                                                    }
                                                    if (Build.VERSION.SDK_INT < 31) {
                                                        return false;
                                                    }
                                                    PerformanceHintManager.Session sessionCreateHintSession = this.A02.createHintSession(new int[]{Process.myTid()}, this.A03 != null ? 0L : 17000000L);
                                                    if (sessionCreateHintSession == null) {
                                                        return false;
                                                    }
                                                    this.A01 = sessionCreateHintSession;
                                                    this.A00 = System.nanoTime();
                                                    return true;
                                                }
                                            };
                                        }
                                        C1L8 c1l8 = C1L8.A00;
                                        C24750yX.A0C(c1l8);
                                        return c1l8;
                                    }

                                    @Override // p000X.C4Ki
                                    public C1MI A02(JSONObject jSONObject2, int i4) {
                                        C24750yX.A0G(jSONObject2, 1);
                                        int iOptInt = jSONObject2.optInt("timeoutInMillis");
                                        C1MI c1mi = new C1MI();
                                        c1mi.A00 = iOptInt;
                                        return c1mi;
                                    }
                                });
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    C4Ki c4Ki3 = (C4Ki) it3.next();
                                    C1KQ c1kq = c1kp.A04;
                                    int iA00 = c4Ki3.A00();
                                    synchronized (c1kq) {
                                        try {
                                            c1kq.A00.put(iA00, c4Ki3);
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            C1KQ c1kq2 = c29771Ks2.A01;
                            synchronized (c1kq2) {
                                try {
                                    sparseArray = c1kq2.A00;
                                    size = sparseArray.size();
                                    iArr = new int[size];
                                    for (int i4 = 0; i4 < size; i4++) {
                                        iArr[i4] = sparseArray.keyAt(i4);
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            for (int i5 = 0; i5 < size; i5++) {
                                int i6 = iArr[i5];
                                String strA00 = C1M8.A00(i6);
                                if (c1ko.A02(i6)) {
                                    C1M9 c1m95 = new C1M9(null, 10, false);
                                    c1m95.A02("booster", strA00);
                                    c1m95.A02("event", "init_single_booster");
                                    c29781Kt.A01 = c1m95;
                                    try {
                                        C4Ki c4KiA003 = c1kq2.A00(i6);
                                        if (c4KiA003 != null) {
                                            c4KiA003.A04(context2);
                                            C29781Kt.A00(c29781Kt, c29781Kt.A01, null);
                                        }
                                    } catch (Throwable th4) {
                                        C29781Kt.A00(c29781Kt, c29781Kt.A01, (short) 87);
                                        C1KU.A00(c1ku.A00, "BoosterBuilderInitializationWithException", th4, i6);
                                    }
                                } else {
                                    synchronized (c1kq2) {
                                        try {
                                            sparseArray.remove(i6);
                                        } catch (Throwable th5) {
                                            throw th5;
                                        }
                                    }
                                }
                            }
                            if (c1ks.A00) {
                                C29781Kt.A00(c29781Kt, c29781Kt.A00, null);
                            }
                            if (!c29771Ks2.A08) {
                                try {
                                    if (!c29771Ks2.A08) {
                                        if (c1ks.A00) {
                                            C1M9 c1m96 = new C1M9(null, 20, false);
                                            c1m96.A02("event", "init_markers");
                                            c29781Kt.A04 = c1m96;
                                        }
                                        if (((C1ME) c1kr.A02.get()) != null) {
                                            C1M9 c1m97 = new C1M9(null, 1, false);
                                            c1m97.A02("event", "init_from_data_readers");
                                            c29781Kt.A03 = c1m97;
                                            InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                                            FbUserSession fbUserSession2 = C19p.A07;
                                            C1BN.A06(interfaceC90234Iy2);
                                            String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36874115302359342L);
                                            SparseArray sparseArray3 = new SparseArray();
                                            if (!strBGD.equals("EMPTY")) {
                                                sparseArray3 = new SparseArray();
                                                try {
                                                    JSONObject jSONObject2 = new JSONObject(strBGD);
                                                    int[] iArrA01 = C1M8.A01();
                                                    int i7 = 0;
                                                    do {
                                                        int i8 = iArrA01[i7];
                                                        String strA002 = C1M8.A00(i8);
                                                        if (jSONObject2.optJSONArray(strA002) != null) {
                                                            JSONArray jSONArray = jSONObject2.getJSONArray(strA002);
                                                            int length = jSONArray.length();
                                                            for (int i9 = 0; i9 < length; i9++) {
                                                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                                                                C1MG c1mg = new C1MG();
                                                                String strOptString = jSONObjectOptJSONObject.optString("osVersion", StrictModeDI.empty);
                                                                if (strOptString == null) {
                                                                    Preconditions.checkNotNull(strOptString);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString.equals(StrictModeDI.empty)) {
                                                                    c1mg.A05 = strOptString;
                                                                }
                                                                String strOptString2 = jSONObjectOptJSONObject.optString("deviceModel", StrictModeDI.empty);
                                                                if (strOptString2 == null) {
                                                                    Preconditions.checkNotNull(strOptString2);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString2.equals(StrictModeDI.empty)) {
                                                                    c1mg.A04 = strOptString2;
                                                                }
                                                                String strOptString3 = jSONObjectOptJSONObject.optString("deviceBrand", StrictModeDI.empty);
                                                                if (strOptString3 == null) {
                                                                    Preconditions.checkNotNull(strOptString3);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString3.equals(StrictModeDI.empty)) {
                                                                    c1mg.A03 = strOptString3;
                                                                }
                                                                String strOptString4 = jSONObjectOptJSONObject.optString("deviceChipset", StrictModeDI.empty);
                                                                if (strOptString4 == null) {
                                                                    Preconditions.checkNotNull(strOptString4);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString4.equals(StrictModeDI.empty)) {
                                                                    c1mg.A02 = strOptString4;
                                                                }
                                                                String strOptString5 = jSONObjectOptJSONObject.optString("appVersion", StrictModeDI.empty);
                                                                if (strOptString5 == null) {
                                                                    Preconditions.checkNotNull(strOptString5);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString5.equals(StrictModeDI.empty)) {
                                                                    c1mg.A01 = strOptString5;
                                                                }
                                                                String strOptString6 = jSONObjectOptJSONObject.optString("appId", StrictModeDI.empty);
                                                                if (strOptString6 == null) {
                                                                    Preconditions.checkNotNull(strOptString6);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString6.equals(StrictModeDI.empty)) {
                                                                    c1mg.A00 = strOptString5;
                                                                }
                                                                String strOptString7 = jSONObjectOptJSONObject.optString("yearClass", StrictModeDI.empty);
                                                                if (strOptString7 == null) {
                                                                    Preconditions.checkNotNull(strOptString7);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (!strOptString7.equals(StrictModeDI.empty)) {
                                                                    c1mg.A06 = strOptString7;
                                                                }
                                                                if (sparseArray3.get(i8) == null) {
                                                                    sparseArray3.put(i8, new ArrayList());
                                                                }
                                                                Object obj2 = sparseArray3.get(i8);
                                                                if (obj2 == null) {
                                                                    Preconditions.checkNotNull(obj2);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                ((List) obj2).add(c1mg);
                                                                sparseArray3.put(i8, obj2);
                                                            }
                                                        }
                                                        i7++;
                                                    } while (i7 < 30);
                                                } catch (JSONException unused) {
                                                    sparseArray3 = new SparseArray();
                                                }
                                            }
                                            c1kl2.A01 = new C1KX(c1kl2.A03, sparseArray3, Long.toString(256002347743983L));
                                            boolean z = false;
                                            C30121Mg c30121Mg2 = null;
                                            try {
                                                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552));
                                                String strBGD2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36874119597326639L);
                                                if (strBGD2.equals("EMPTY")) {
                                                    c30121Mg = new C30121Mg(new SparseArray(), 0);
                                                } else {
                                                    try {
                                                        new SparseArray();
                                                        ArrayList arrayList2 = new ArrayList();
                                                        JSONObject jSONObject3 = new JSONObject(strBGD2);
                                                        int i10 = 1;
                                                        if (!jSONObject3.has("config_v2") || (jSONArrayOptJSONArray = jSONObject3.optJSONArray("config_v2")) == null || jSONArrayOptJSONArray.length() <= 0) {
                                                            sparseArray2 = new SparseArray();
                                                            try {
                                                                JSONArray jSONArray2 = jSONObject3.getJSONArray("actions");
                                                                int length2 = jSONArray2.length();
                                                                for (int i11 = 0; i11 < length2; i11++) {
                                                                    try {
                                                                        jSONObject = jSONArray2.getJSONObject(i11);
                                                                    } catch (C79193m9 e) {
                                                                        arrayList2.add(e);
                                                                    }
                                                                    try {
                                                                        int i12 = jSONObject.getJSONObject("trigger").getJSONObject("qpl").getInt("markerId");
                                                                        JSONObject jSONObject4 = jSONObject.getJSONObject("type").getJSONObject("optimization");
                                                                        JSONObject jSONObject5 = jSONObject4.getJSONObject("type");
                                                                        int[] iArrA012 = C1M8.A01();
                                                                        int i13 = 0;
                                                                        while (true) {
                                                                            int i14 = iArrA012[i13];
                                                                            if (jSONObject5.isNull(C1M8.A00(i14))) {
                                                                                i13++;
                                                                                if (i13 < 30) {
                                                                                }
                                                                            } else if (i14 != -1 && (c4KiA002 = c1kq2.A00(i14)) != null && c4KiA002 != C1MH.A00) {
                                                                                JSONArray jSONArrayOptJSONArray2 = jSONObject4.optJSONArray("blacklistedInstanceKeys");
                                                                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                                                                if (jSONArrayOptJSONArray2 != null) {
                                                                                    int length3 = jSONArrayOptJSONArray2.length();
                                                                                    for (int i15 = 0; i15 < length3; i15++) {
                                                                                        AnonymousClass001.A1J(hashSetA0x, jSONArrayOptJSONArray2.getInt(i15));
                                                                                    }
                                                                                }
                                                                                JSONObject jSONObjectOptJSONObject2 = jSONObject5.optJSONObject(C1M8.A00(i14));
                                                                                if (jSONObjectOptJSONObject2 != null) {
                                                                                    C4Ki c4KiA004 = c1kq2.A00(i14);
                                                                                    C1M8 c1m8 = new C1M8(c4KiA004 == null ? null : c4KiA004.A02(jSONObjectOptJSONObject2, i12), i14, i12);
                                                                                    c1m8.A02 = hashSetA0x;
                                                                                    int i16 = c1m8.A04;
                                                                                    if (sparseArray2.get(i16) == null) {
                                                                                        sparseArray2.put(i16, AnonymousClass001.A0t());
                                                                                    }
                                                                                    List list2 = (List) sparseArray2.get(i16);
                                                                                    Preconditions.checkNotNull(list2);
                                                                                    list2.add(c1m8);
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("type");
                                                                        throw new C79193m9(jSONObjectOptJSONObject3 == null ? AbstractC10760Rg.A0Z("Unknown Optimization: ", e2.getMessage() != null ? e2.getMessage() : AbstractC22351AkC.A00(421)) : A00(e2, jSONObjectOptJSONObject3), 1);
                                                                    }
                                                                }
                                                            } catch (Exception e3) {
                                                                throw new C79193m9(e3.getMessage(), 1);
                                                            }
                                                        } else {
                                                            sparseArray2 = new SparseArray();
                                                            try {
                                                                int length4 = jSONArrayOptJSONArray.length();
                                                                for (int i17 = 0; i17 < length4; i17++) {
                                                                    JSONObject jSONObject6 = jSONArrayOptJSONArray.getJSONObject(i17);
                                                                    JSONArray jSONArray3 = jSONArrayOptJSONArray.getJSONObject(i17).getJSONArray("markers");
                                                                    try {
                                                                        int length5 = jSONArray3.length();
                                                                        for (int i18 = 0; i18 < length5; i18++) {
                                                                            int i19 = jSONArray3.getInt(i18);
                                                                            JSONObject jSONObject7 = jSONObject6.getJSONObject("optimization");
                                                                            JSONObject jSONObject8 = jSONObject7.getJSONObject("type");
                                                                            int[] iArrA013 = C1M8.A01();
                                                                            int i20 = 0;
                                                                            while (true) {
                                                                                int i21 = iArrA013[i20];
                                                                                if (!jSONObject8.isNull(C1M8.A00(i21))) {
                                                                                    break;
                                                                                }
                                                                                i20++;
                                                                                if (i20 < 30) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Exception e4) {
                                                                        arrayList2.add(new C79193m9(A00(e4, jSONObject6), 1));
                                                                    }
                                                                }
                                                                i10 = 2;
                                                            } catch (Exception e5) {
                                                                throw new C79193m9(e5.getMessage(), 2);
                                                            }
                                                        }
                                                        c30121Mg = new C30121Mg(sparseArray2, i10);
                                                        c30121Mg.A02.addAll(arrayList2);
                                                    } catch (JSONException e6) {
                                                        throw new C4YL(e6.getMessage());
                                                    }
                                                }
                                                c30121Mg2 = c30121Mg;
                                                size3 = c30121Mg.A01.size();
                                            } catch (C79193m9 e7) {
                                                e = e7;
                                                size3 = 0;
                                            } catch (Exception e8) {
                                                e = e8;
                                                size3 = 0;
                                            }
                                            try {
                                                size4 = c30121Mg.A02.size();
                                            } catch (C79193m9 e9) {
                                                e = e9;
                                                size4 = 0;
                                                i3 = e.version;
                                                c1ku.A00.softReport("MobileBoost", "InvalidConfigurationWithException", e);
                                                if (c30121Mg2 != null) {
                                                }
                                                int size5 = sparseArray3.size();
                                                c1m92 = c29781Kt.A03;
                                                if (c1m92 != null) {
                                                }
                                                C1M9 c1m98 = new C1M9(null, 1, false);
                                                c1m98.A02("event", "init_from_optimizations");
                                                c29781Kt.A05 = c1m98;
                                                C02M.A05("MessengerOptimizationProvider.initializeOptimizations", -1706854876);
                                                if (FbInjector.A02 != null) {
                                                }
                                                C24750yX.A0C(contextA00);
                                                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                FbUserSession fbUserSession3 = C19p.A07;
                                                C1BN.A06(interfaceC90234Iy3);
                                                if (!c1kl2.A01.A00(5)) {
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322723105885522L)) {
                                                }
                                                List<C4C9> list3 = c1kl2.A0E;
                                                list3.add((C30161Mk) c1kl2.A04.A00.get());
                                                list3.add((C30171Ml) c1kl2.A05.A00.get());
                                                list3.add((C30181Mm) c1kl2.A06.A00.get());
                                                list3.add((C30191Mn) c1kl2.A0F.getValue());
                                                while (r12.hasNext()) {
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312260565603017L)) {
                                                }
                                                c1kl2.A04(11, 719983200);
                                                c1kl2.A04(11, 554175916);
                                                c1kw = (C1KW) ((AbstractC90364Jq) c1kl2).A01.get(5505027);
                                                if (c1kw != null) {
                                                }
                                                C02M.A00(533378936);
                                                C29781Kt.A00(c29781Kt, c29781Kt.A05, null);
                                                SparseArray sparseArray4 = c29771Ks2.A00;
                                                size2 = sparseArray4.size();
                                                int[] iArr2 = new int[size2];
                                                while (i < size2) {
                                                }
                                                HashSet hashSet = new HashSet();
                                                int i22 = 0;
                                                while (i < r7) {
                                                }
                                                while (i2 < size2) {
                                                }
                                                int[] iArr3 = new int[hashSet.size()];
                                                it = hashSet.iterator();
                                                while (it.hasNext()) {
                                                }
                                                c1kl2.A02 = iArr3;
                                                c29771Ks2.A08 = true;
                                                ((QuickPerformanceLogger) C272118f.A01(16494)).updateListenerMarkers();
                                                if (c1ks.A00) {
                                                }
                                                c1kr.A00().post(new Runnable() { // from class: X.1Re
                                                    public static final String __redex_internal_original_name = "MobileBoostInitializer$1";

                                                    public RunnableC31101Re() {
                                                    }

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        C29771Ks c29771Ks3 = c29771Ks;
                                                        for (int i23 : c29771Ks3.A05.A02) {
                                                            C1KW c1kw2 = (C1KW) c29771Ks3.A00.get(i23);
                                                            if (c1kw2 != null) {
                                                                Iterator it4 = c1kw2.A01().iterator();
                                                                while (it4.hasNext()) {
                                                                    C1M8 c1m82 = (C1M8) it4.next();
                                                                    try {
                                                                        C1KW.A00(c1kw2, c1m82);
                                                                    } catch (Error | Exception e10) {
                                                                        C1KU.A00(c1kw2.A05.A00, "BoosterInitializationWithException", e10, c1m82.A04);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                });
                                                if (c1ko.A01()) {
                                                }
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.add(c1kl2);
                                                arrayList3.add(new C4JA(handlerA00) { // from class: X.1Rm
                                                    public final Handler A00;

                                                    public C31171Rm(Handler handlerA002) {
                                                        this.A00 = handlerA002;
                                                    }

                                                    @Override // p000X.C4JA
                                                    public void A8j() {
                                                        this.A00.post(new Runnable() { // from class: X.4xN
                                                            public static final String __redex_internal_original_name = "AppStateAnalyticsListener$1";

                                                            public RunnableC105514xN() {
                                                            }

                                                            public static long A00(int[] iArr4, double d) {
                                                                int i23 = iArr4[1];
                                                                int i24 = iArr4[0];
                                                                return (i24 + ((int) ((i23 - i24) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                            }

                                                            public static String A01(boolean z2) {
                                                                String str;
                                                                JSONArray jSONArray4 = new JSONArray();
                                                                for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                                    if (supportedTypes != null && supportedTypes.length != 0 && (str = supportedTypes[0]) != null && true == str.startsWith("video") && z2 == mediaCodecInfo.isEncoder()) {
                                                                        try {
                                                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                            jSONObjectA15.put("name", mediaCodecInfo.getName());
                                                                            jSONObjectA15.put("support_types", new JSONArray(mediaCodecInfo.getSupportedTypes()));
                                                                            if (Build.VERSION.SDK_INT >= 29) {
                                                                                AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA15);
                                                                            }
                                                                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                                                            JSONArray jSONArray5 = new JSONArray();
                                                                            JSONArray jSONArray6 = new JSONArray();
                                                                            if (capabilitiesForType != null) {
                                                                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                                                                    jSONArray5.put(codecProfileLevel.profile);
                                                                                    jSONArray6.put(codecProfileLevel.level);
                                                                                }
                                                                            }
                                                                            jSONObjectA15.put(AbstractC76793hO.A00(86), jSONArray5);
                                                                            jSONObjectA15.put("levels", jSONArray6);
                                                                            jSONArray4.put(jSONObjectA15);
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                    }
                                                                }
                                                                String string = jSONArray4.toString();
                                                                return string == null ? "[]" : string;
                                                            }

                                                            public static String A02(boolean z2) {
                                                                String[] strArr = {"video/hevc", "video/avc", "video/x-vnd.on2.vp9", "video/x-vnd.on2.vp8", "video/av01"};
                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                for (int i23 = 0; i23 < 5; i23++) {
                                                                    String str = strArr[i23];
                                                                    try {
                                                                        JSONArray jSONArray4 = new JSONArray();
                                                                        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                            if (Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str) && z2 == mediaCodecInfo.isEncoder()) {
                                                                                try {
                                                                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                    jSONObjectA152.put("name", mediaCodecInfo.getName());
                                                                                    int i24 = Build.VERSION.SDK_INT;
                                                                                    if (i24 >= 29) {
                                                                                        AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA152);
                                                                                    }
                                                                                    for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                                                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                                                                        if (capabilitiesForType != null) {
                                                                                            A03(capabilitiesForType, jSONObjectA152);
                                                                                            if (z2) {
                                                                                                MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                                                                                if (encoderCapabilities != null) {
                                                                                                    jSONObjectA152.put("complexity_range", encoderCapabilities.getComplexityRange());
                                                                                                    JSONArray jSONArray5 = new JSONArray();
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(2)) {
                                                                                                        jSONArray5.put("CBR");
                                                                                                    }
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(1)) {
                                                                                                        jSONArray5.put("VBR");
                                                                                                    }
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(0)) {
                                                                                                        jSONArray5.put("CQ");
                                                                                                    }
                                                                                                    jSONObjectA152.put("bitrate_mode", jSONArray5);
                                                                                                    if (i24 >= 29) {
                                                                                                        A04(encoderCapabilities, jSONObjectA152);
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                                                                                if (videoCapabilities != null) {
                                                                                                    jSONObjectA152.put("supported_frame_rates", videoCapabilities.getSupportedFrameRates());
                                                                                                    jSONObjectA152.put("bitrate_range", videoCapabilities.getBitrateRange());
                                                                                                    jSONObjectA152.put("supported_heights", videoCapabilities.getSupportedHeights());
                                                                                                    jSONObjectA152.put("supported_widths", videoCapabilities.getSupportedWidths());
                                                                                                    if (i24 >= 29) {
                                                                                                        AbstractC105534xP.A00(videoCapabilities, jSONObjectA152);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    jSONArray4.put(jSONObjectA152);
                                                                                } catch (Throwable unused2) {
                                                                                }
                                                                            }
                                                                        }
                                                                        jSONObjectA15.put(str, jSONArray4);
                                                                    } catch (Throwable unused3) {
                                                                    }
                                                                }
                                                                return jSONObjectA15.toString();
                                                            }

                                                            public static void A03(MediaCodecInfo.CodecCapabilities codecCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                jSONObject9.put("max_supported_instances", codecCapabilities.getMaxSupportedInstances());
                                                            }

                                                            public static void A04(MediaCodecInfo.EncoderCapabilities encoderCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                jSONObject9.put("quality_range", encoderCapabilities.getQualityRange());
                                                            }

                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
                                                            /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                ArrayList arrayListA0v;
                                                                Map mapA03;
                                                                long jA00;
                                                                String str;
                                                                DisplayManager displayManager;
                                                                Display[] displays;
                                                                String string;
                                                                int[] supportedHdrTypes;
                                                                String strA0k;
                                                                String str2;
                                                                File[] fileArrListFiles;
                                                                Object objA15;
                                                                C1KS c1ksA002 = C1KS.A00();
                                                                while (true) {
                                                                    Queue queue = c1ksA002.A03;
                                                                    if (queue.isEmpty()) {
                                                                        break;
                                                                    }
                                                                    C1M9 c1m99 = (C1M9) queue.poll();
                                                                    if (c1m99 != null) {
                                                                        C1KS.A01(c1m99, C1L3.A00);
                                                                    }
                                                                }
                                                                List list4 = c1ksA002.A02;
                                                                synchronized (list4) {
                                                                    arrayListA0v = AnonymousClass001.A0v(list4);
                                                                }
                                                                Iterator it4 = arrayListA0v.iterator();
                                                                while (it4.hasNext()) {
                                                                    C55332de c55332de = (C55332de) it4.next();
                                                                    if (!c55332de.A00) {
                                                                        c55332de.A00 = true;
                                                                        try {
                                                                            C4Ki c4Ki4 = c55332de.A01;
                                                                            if (c4Ki4 != null && (mapA03 = c4Ki4.A03()) != null) {
                                                                                C1M9 c1m910 = new C1M9(0, 45, true);
                                                                                c1m910.A02("event", "cpu_boost_device_compatibility");
                                                                                Iterator itA12 = AnonymousClass001.A12(mapA03);
                                                                                while (itA12.hasNext()) {
                                                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                                    String strA0j = AnonymousClass001.A0j(entryA13);
                                                                                    String strA0i = AnonymousClass001.A0i(entryA13);
                                                                                    if (strA0i == null) {
                                                                                        strA0i = "no data";
                                                                                    }
                                                                                    c1m910.A02(strA0j, strA0i);
                                                                                }
                                                                                c1m910.A02("build_product", Build.PRODUCT);
                                                                                c1m910.A02("build_model", Build.MODEL);
                                                                                c1m910.A02("build_brand", Build.BRAND);
                                                                                c1m910.A02("build_board", Build.BOARD);
                                                                                c1m910.A02("build_device", Build.DEVICE);
                                                                                c1m910.A02("build_manufacturer", Build.MANUFACTURER);
                                                                                C1KY c1kyA00 = C1KY.A00();
                                                                                c1m910.A02(C18M.A00(347), c1kyA00.A00);
                                                                                String str3 = c1kyA00.A01;
                                                                                c1m910.A02("chip_vendor", str3);
                                                                                c1m910.A02(C18M.A00(2004), String.valueOf(AnonymousClass000.A00(257).equals(str3)));
                                                                                c1m910.A02(C18M.A00(2006), String.valueOf("samsung".equals(str3)));
                                                                                c1m910.A02(C18M.A00(2002), String.valueOf("mediatek".equals(str3)));
                                                                                c1m910.A02(C18M.A00(2007), String.valueOf(AnonymousClass000.A00(146).equals(str3)));
                                                                                c1m910.A02(C18M.A00(2000), String.valueOf(AnonymousClass000.A00(237).equals(str3)));
                                                                                C29591Ka c29591Ka = C1KY.A00().A08;
                                                                                c1m910.A01("cores", c29591Ka.A02);
                                                                                c1m910.A02(C18M.A00(1440), String.valueOf(c29591Ka.A07));
                                                                                if (c29591Ka.A07) {
                                                                                    c1m910.A01(C18M.A00(1466), A00(c29591Ka.A0C, 0.0d));
                                                                                    c1m910.A01(C18M.A00(1465), A00(c29591Ka.A0C, 1.0d));
                                                                                    c1m910.A01(C18M.A00(1030), A00(c29591Ka.A0A, 0.0d));
                                                                                    c1m910.A01(C18M.A00(1029), A00(c29591Ka.A0A, 1.0d));
                                                                                    c1m910.A01(C18M.A00(1464), c29591Ka.A03);
                                                                                    c1m910.A01("big_cores", c29591Ka.A00);
                                                                                    int i23 = c29591Ka.A05;
                                                                                    if (i23 != 0) {
                                                                                        c1m910.A01("mid_cores", i23);
                                                                                    }
                                                                                    c1m910.A01(C18M.A00(1467), c29591Ka.A04);
                                                                                    jA00 = c29591Ka.A01;
                                                                                    str = "big_index";
                                                                                } else {
                                                                                    c1m910.A01("freq_min", A00(c29591Ka.A0B, 0.0d));
                                                                                    jA00 = A00(c29591Ka.A0B, 1.0d);
                                                                                    str = "freq_max";
                                                                                }
                                                                                c1m910.A01(str, jA00);
                                                                                c1m910.A02("prebuild", String.valueOf(c29591Ka.A09));
                                                                                c1m910.A02("video_decode", A01(false));
                                                                                c1m910.A02("video_encode", A01(true));
                                                                                c1m910.A02("format_decode", A02(false));
                                                                                c1m910.A02("format_encode", A02(true));
                                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                int i24 = 0;
                                                                                String[] strArr = {"/vendor/etc/", "/etc", "/system/etc/"};
                                                                                do {
                                                                                    File fileA0G = AnonymousClass001.A0G(strArr[i24]);
                                                                                    if (fileA0G.exists() && (fileArrListFiles = fileA0G.listFiles()) != null) {
                                                                                        for (File file : fileArrListFiles) {
                                                                                            String name = file.getName();
                                                                                            if (name.startsWith("media_codecs_performance") && name.endsWith(".xml")) {
                                                                                                try {
                                                                                                    String canonicalPath = file.getCanonicalPath();
                                                                                                    jSONObjectA15.put(canonicalPath, "Start");
                                                                                                    if (file.canRead()) {
                                                                                                        objA15 = AnonymousClass001.A15();
                                                                                                        try {
                                                                                                            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                                                                                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                                                                                                            xmlPullParserNewPullParser.setInput(new FileReader(file));
                                                                                                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                                                                                                if (eventType == 2) {
                                                                                                                    String name2 = xmlPullParserNewPullParser.getName();
                                                                                                                    if (name2.equals("MediaCodec")) {
                                                                                                                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(0);
                                                                                                                        jSONObjectA152.put("type", xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                        jSONObjectA152.put("limits", AnonymousClass001.A15());
                                                                                                                        objA15.put(attributeValue, jSONObjectA152);
                                                                                                                    } else if (name2.equals("Limit")) {
                                                                                                                        jSONObjectA152.getJSONObject("limits").put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                    }
                                                                                                                } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("MediaCodec")) {
                                                                                                                    jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable unused2) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        objA15 = "Can't Read";
                                                                                                    }
                                                                                                    jSONObjectA15.put(canonicalPath, objA15);
                                                                                                } catch (Throwable unused3) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i24++;
                                                                                } while (i24 < 3);
                                                                                c1m910.A02("achievable_fps", jSONObjectA15.toString());
                                                                                Context context3 = C55332de.A04;
                                                                                if (context3 != null && (displayManager = (DisplayManager) context3.getSystemService("display")) != null && (displays = displayManager.getDisplays()) != null) {
                                                                                    c1m910.A02("display_count", String.valueOf(displays.length));
                                                                                    Display display = displayManager.getDisplay(0);
                                                                                    if (display != null && (string = display.toString()) != null) {
                                                                                        c1m910.A02("default_display_info", string);
                                                                                        Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
                                                                                        if (hdrCapabilities != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                                                                                            int length6 = supportedHdrTypes.length;
                                                                                            c1m910.A02("hdr_supported", String.valueOf(C18O.A1U(length6, 1)));
                                                                                            c1m910.A02("hdr_type_count", String.valueOf(length6));
                                                                                            for (int i25 = 0; i25 < length6; i25++) {
                                                                                                int i26 = supportedHdrTypes[i25];
                                                                                                if (i26 == 1) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_DOLBY_VISION";
                                                                                                } else if (i26 == 2) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_HDR10";
                                                                                                } else if (i26 != 3) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = i26 != 4 ? "INVALID_HDR_TYPE" : "HDR_TYPE_HDR10_PLUS";
                                                                                                } else {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_HLG";
                                                                                                }
                                                                                                c1m910.A02(strA0k, str2);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c55332de.A03.Bfi(c1m910);
                                                                            }
                                                                        } catch (Error | Exception e10) {
                                                                            c55332de.A02.A00.softReport("MobileBoost", C18M.A00(857), e10);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        });
                                                    }

                                                    @Override // p000X.C4JA
                                                    public void A8k() {
                                                    }
                                                });
                                                if (AppStatusListener.A06 == null) {
                                                }
                                                if (c1ks.A00) {
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                                size4 = 0;
                                                i3 = 0;
                                                c1ku.A00.softReport("MobileBoost", "InvalidConfigurationWithException", e);
                                                if (c30121Mg2 != null) {
                                                }
                                                int size52 = sparseArray3.size();
                                                c1m92 = c29781Kt.A03;
                                                if (c1m92 != null) {
                                                }
                                                C1M9 c1m982 = new C1M9(null, 1, false);
                                                c1m982.A02("event", "init_from_optimizations");
                                                c29781Kt.A05 = c1m982;
                                                C02M.A05("MessengerOptimizationProvider.initializeOptimizations", -1706854876);
                                                if (FbInjector.A02 != null) {
                                                }
                                                C24750yX.A0C(contextA00);
                                                InterfaceC90234Iy interfaceC90234Iy32 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                FbUserSession fbUserSession32 = C19p.A07;
                                                C1BN.A06(interfaceC90234Iy32);
                                                if (!c1kl2.A01.A00(5)) {
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322723105885522L)) {
                                                }
                                                List<C4C9> list32 = c1kl2.A0E;
                                                list32.add((C30161Mk) c1kl2.A04.A00.get());
                                                list32.add((C30171Ml) c1kl2.A05.A00.get());
                                                list32.add((C30181Mm) c1kl2.A06.A00.get());
                                                list32.add((C30191Mn) c1kl2.A0F.getValue());
                                                while (r12.hasNext()) {
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312260565603017L)) {
                                                }
                                                c1kl2.A04(11, 719983200);
                                                c1kl2.A04(11, 554175916);
                                                c1kw = (C1KW) ((AbstractC90364Jq) c1kl2).A01.get(5505027);
                                                if (c1kw != null) {
                                                }
                                                C02M.A00(533378936);
                                                C29781Kt.A00(c29781Kt, c29781Kt.A05, null);
                                                SparseArray sparseArray42 = c29771Ks2.A00;
                                                size2 = sparseArray42.size();
                                                int[] iArr22 = new int[size2];
                                                while (i < size2) {
                                                }
                                                HashSet hashSet2 = new HashSet();
                                                int i222 = 0;
                                                while (i < r7) {
                                                }
                                                while (i2 < size2) {
                                                }
                                                int[] iArr32 = new int[hashSet2.size()];
                                                it = hashSet2.iterator();
                                                while (it.hasNext()) {
                                                }
                                                c1kl2.A02 = iArr32;
                                                c29771Ks2.A08 = true;
                                                ((QuickPerformanceLogger) C272118f.A01(16494)).updateListenerMarkers();
                                                if (c1ks.A00) {
                                                }
                                                c1kr.A00().post(new Runnable() { // from class: X.1Re
                                                    public static final String __redex_internal_original_name = "MobileBoostInitializer$1";

                                                    public RunnableC31101Re() {
                                                    }

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        C29771Ks c29771Ks3 = c29771Ks;
                                                        for (int i23 : c29771Ks3.A05.A02) {
                                                            C1KW c1kw2 = (C1KW) c29771Ks3.A00.get(i23);
                                                            if (c1kw2 != null) {
                                                                Iterator it4 = c1kw2.A01().iterator();
                                                                while (it4.hasNext()) {
                                                                    C1M8 c1m82 = (C1M8) it4.next();
                                                                    try {
                                                                        C1KW.A00(c1kw2, c1m82);
                                                                    } catch (Error | Exception e102) {
                                                                        C1KU.A00(c1kw2.A05.A00, "BoosterInitializationWithException", e102, c1m82.A04);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                });
                                                if (c1ko.A01()) {
                                                }
                                                ArrayList arrayList32 = new ArrayList();
                                                arrayList32.add(c1kl2);
                                                arrayList32.add(new C4JA(handlerA002) { // from class: X.1Rm
                                                    public final Handler A00;

                                                    public C31171Rm(Handler handlerA002) {
                                                        this.A00 = handlerA002;
                                                    }

                                                    @Override // p000X.C4JA
                                                    public void A8j() {
                                                        this.A00.post(new Runnable() { // from class: X.4xN
                                                            public static final String __redex_internal_original_name = "AppStateAnalyticsListener$1";

                                                            public RunnableC105514xN() {
                                                            }

                                                            public static long A00(int[] iArr4, double d) {
                                                                int i23 = iArr4[1];
                                                                int i24 = iArr4[0];
                                                                return (i24 + ((int) ((i23 - i24) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                            }

                                                            public static String A01(boolean z2) {
                                                                String str;
                                                                JSONArray jSONArray4 = new JSONArray();
                                                                for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                                    if (supportedTypes != null && supportedTypes.length != 0 && (str = supportedTypes[0]) != null && true == str.startsWith("video") && z2 == mediaCodecInfo.isEncoder()) {
                                                                        try {
                                                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                            jSONObjectA15.put("name", mediaCodecInfo.getName());
                                                                            jSONObjectA15.put("support_types", new JSONArray(mediaCodecInfo.getSupportedTypes()));
                                                                            if (Build.VERSION.SDK_INT >= 29) {
                                                                                AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA15);
                                                                            }
                                                                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                                                            JSONArray jSONArray5 = new JSONArray();
                                                                            JSONArray jSONArray6 = new JSONArray();
                                                                            if (capabilitiesForType != null) {
                                                                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                                                                    jSONArray5.put(codecProfileLevel.profile);
                                                                                    jSONArray6.put(codecProfileLevel.level);
                                                                                }
                                                                            }
                                                                            jSONObjectA15.put(AbstractC76793hO.A00(86), jSONArray5);
                                                                            jSONObjectA15.put("levels", jSONArray6);
                                                                            jSONArray4.put(jSONObjectA15);
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                    }
                                                                }
                                                                String string = jSONArray4.toString();
                                                                return string == null ? "[]" : string;
                                                            }

                                                            public static String A02(boolean z2) {
                                                                String[] strArr = {"video/hevc", "video/avc", "video/x-vnd.on2.vp9", "video/x-vnd.on2.vp8", "video/av01"};
                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                for (int i23 = 0; i23 < 5; i23++) {
                                                                    String str = strArr[i23];
                                                                    try {
                                                                        JSONArray jSONArray4 = new JSONArray();
                                                                        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                            if (Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str) && z2 == mediaCodecInfo.isEncoder()) {
                                                                                try {
                                                                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                    jSONObjectA152.put("name", mediaCodecInfo.getName());
                                                                                    int i24 = Build.VERSION.SDK_INT;
                                                                                    if (i24 >= 29) {
                                                                                        AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA152);
                                                                                    }
                                                                                    for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                                                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                                                                        if (capabilitiesForType != null) {
                                                                                            A03(capabilitiesForType, jSONObjectA152);
                                                                                            if (z2) {
                                                                                                MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                                                                                if (encoderCapabilities != null) {
                                                                                                    jSONObjectA152.put("complexity_range", encoderCapabilities.getComplexityRange());
                                                                                                    JSONArray jSONArray5 = new JSONArray();
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(2)) {
                                                                                                        jSONArray5.put("CBR");
                                                                                                    }
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(1)) {
                                                                                                        jSONArray5.put("VBR");
                                                                                                    }
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(0)) {
                                                                                                        jSONArray5.put("CQ");
                                                                                                    }
                                                                                                    jSONObjectA152.put("bitrate_mode", jSONArray5);
                                                                                                    if (i24 >= 29) {
                                                                                                        A04(encoderCapabilities, jSONObjectA152);
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                                                                                if (videoCapabilities != null) {
                                                                                                    jSONObjectA152.put("supported_frame_rates", videoCapabilities.getSupportedFrameRates());
                                                                                                    jSONObjectA152.put("bitrate_range", videoCapabilities.getBitrateRange());
                                                                                                    jSONObjectA152.put("supported_heights", videoCapabilities.getSupportedHeights());
                                                                                                    jSONObjectA152.put("supported_widths", videoCapabilities.getSupportedWidths());
                                                                                                    if (i24 >= 29) {
                                                                                                        AbstractC105534xP.A00(videoCapabilities, jSONObjectA152);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    jSONArray4.put(jSONObjectA152);
                                                                                } catch (Throwable unused2) {
                                                                                }
                                                                            }
                                                                        }
                                                                        jSONObjectA15.put(str, jSONArray4);
                                                                    } catch (Throwable unused3) {
                                                                    }
                                                                }
                                                                return jSONObjectA15.toString();
                                                            }

                                                            public static void A03(MediaCodecInfo.CodecCapabilities codecCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                jSONObject9.put("max_supported_instances", codecCapabilities.getMaxSupportedInstances());
                                                            }

                                                            public static void A04(MediaCodecInfo.EncoderCapabilities encoderCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                jSONObject9.put("quality_range", encoderCapabilities.getQualityRange());
                                                            }

                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
                                                            /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                ArrayList arrayListA0v;
                                                                Map mapA03;
                                                                long jA00;
                                                                String str;
                                                                DisplayManager displayManager;
                                                                Display[] displays;
                                                                String string;
                                                                int[] supportedHdrTypes;
                                                                String strA0k;
                                                                String str2;
                                                                File[] fileArrListFiles;
                                                                Object objA15;
                                                                C1KS c1ksA002 = C1KS.A00();
                                                                while (true) {
                                                                    Queue queue = c1ksA002.A03;
                                                                    if (queue.isEmpty()) {
                                                                        break;
                                                                    }
                                                                    C1M9 c1m99 = (C1M9) queue.poll();
                                                                    if (c1m99 != null) {
                                                                        C1KS.A01(c1m99, C1L3.A00);
                                                                    }
                                                                }
                                                                List list4 = c1ksA002.A02;
                                                                synchronized (list4) {
                                                                    arrayListA0v = AnonymousClass001.A0v(list4);
                                                                }
                                                                Iterator it4 = arrayListA0v.iterator();
                                                                while (it4.hasNext()) {
                                                                    C55332de c55332de = (C55332de) it4.next();
                                                                    if (!c55332de.A00) {
                                                                        c55332de.A00 = true;
                                                                        try {
                                                                            C4Ki c4Ki4 = c55332de.A01;
                                                                            if (c4Ki4 != null && (mapA03 = c4Ki4.A03()) != null) {
                                                                                C1M9 c1m910 = new C1M9(0, 45, true);
                                                                                c1m910.A02("event", "cpu_boost_device_compatibility");
                                                                                Iterator itA12 = AnonymousClass001.A12(mapA03);
                                                                                while (itA12.hasNext()) {
                                                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                                    String strA0j = AnonymousClass001.A0j(entryA13);
                                                                                    String strA0i = AnonymousClass001.A0i(entryA13);
                                                                                    if (strA0i == null) {
                                                                                        strA0i = "no data";
                                                                                    }
                                                                                    c1m910.A02(strA0j, strA0i);
                                                                                }
                                                                                c1m910.A02("build_product", Build.PRODUCT);
                                                                                c1m910.A02("build_model", Build.MODEL);
                                                                                c1m910.A02("build_brand", Build.BRAND);
                                                                                c1m910.A02("build_board", Build.BOARD);
                                                                                c1m910.A02("build_device", Build.DEVICE);
                                                                                c1m910.A02("build_manufacturer", Build.MANUFACTURER);
                                                                                C1KY c1kyA00 = C1KY.A00();
                                                                                c1m910.A02(C18M.A00(347), c1kyA00.A00);
                                                                                String str3 = c1kyA00.A01;
                                                                                c1m910.A02("chip_vendor", str3);
                                                                                c1m910.A02(C18M.A00(2004), String.valueOf(AnonymousClass000.A00(257).equals(str3)));
                                                                                c1m910.A02(C18M.A00(2006), String.valueOf("samsung".equals(str3)));
                                                                                c1m910.A02(C18M.A00(2002), String.valueOf("mediatek".equals(str3)));
                                                                                c1m910.A02(C18M.A00(2007), String.valueOf(AnonymousClass000.A00(146).equals(str3)));
                                                                                c1m910.A02(C18M.A00(2000), String.valueOf(AnonymousClass000.A00(237).equals(str3)));
                                                                                C29591Ka c29591Ka = C1KY.A00().A08;
                                                                                c1m910.A01("cores", c29591Ka.A02);
                                                                                c1m910.A02(C18M.A00(1440), String.valueOf(c29591Ka.A07));
                                                                                if (c29591Ka.A07) {
                                                                                    c1m910.A01(C18M.A00(1466), A00(c29591Ka.A0C, 0.0d));
                                                                                    c1m910.A01(C18M.A00(1465), A00(c29591Ka.A0C, 1.0d));
                                                                                    c1m910.A01(C18M.A00(1030), A00(c29591Ka.A0A, 0.0d));
                                                                                    c1m910.A01(C18M.A00(1029), A00(c29591Ka.A0A, 1.0d));
                                                                                    c1m910.A01(C18M.A00(1464), c29591Ka.A03);
                                                                                    c1m910.A01("big_cores", c29591Ka.A00);
                                                                                    int i23 = c29591Ka.A05;
                                                                                    if (i23 != 0) {
                                                                                        c1m910.A01("mid_cores", i23);
                                                                                    }
                                                                                    c1m910.A01(C18M.A00(1467), c29591Ka.A04);
                                                                                    jA00 = c29591Ka.A01;
                                                                                    str = "big_index";
                                                                                } else {
                                                                                    c1m910.A01("freq_min", A00(c29591Ka.A0B, 0.0d));
                                                                                    jA00 = A00(c29591Ka.A0B, 1.0d);
                                                                                    str = "freq_max";
                                                                                }
                                                                                c1m910.A01(str, jA00);
                                                                                c1m910.A02("prebuild", String.valueOf(c29591Ka.A09));
                                                                                c1m910.A02("video_decode", A01(false));
                                                                                c1m910.A02("video_encode", A01(true));
                                                                                c1m910.A02("format_decode", A02(false));
                                                                                c1m910.A02("format_encode", A02(true));
                                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                int i24 = 0;
                                                                                String[] strArr = {"/vendor/etc/", "/etc", "/system/etc/"};
                                                                                do {
                                                                                    File fileA0G = AnonymousClass001.A0G(strArr[i24]);
                                                                                    if (fileA0G.exists() && (fileArrListFiles = fileA0G.listFiles()) != null) {
                                                                                        for (File file : fileArrListFiles) {
                                                                                            String name = file.getName();
                                                                                            if (name.startsWith("media_codecs_performance") && name.endsWith(".xml")) {
                                                                                                try {
                                                                                                    String canonicalPath = file.getCanonicalPath();
                                                                                                    jSONObjectA15.put(canonicalPath, "Start");
                                                                                                    if (file.canRead()) {
                                                                                                        objA15 = AnonymousClass001.A15();
                                                                                                        try {
                                                                                                            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                                                                                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                                                                                                            xmlPullParserNewPullParser.setInput(new FileReader(file));
                                                                                                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                                                                                                if (eventType == 2) {
                                                                                                                    String name2 = xmlPullParserNewPullParser.getName();
                                                                                                                    if (name2.equals("MediaCodec")) {
                                                                                                                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(0);
                                                                                                                        jSONObjectA152.put("type", xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                        jSONObjectA152.put("limits", AnonymousClass001.A15());
                                                                                                                        objA15.put(attributeValue, jSONObjectA152);
                                                                                                                    } else if (name2.equals("Limit")) {
                                                                                                                        jSONObjectA152.getJSONObject("limits").put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                    }
                                                                                                                } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("MediaCodec")) {
                                                                                                                    jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable unused2) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        objA15 = "Can't Read";
                                                                                                    }
                                                                                                    jSONObjectA15.put(canonicalPath, objA15);
                                                                                                } catch (Throwable unused3) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i24++;
                                                                                } while (i24 < 3);
                                                                                c1m910.A02("achievable_fps", jSONObjectA15.toString());
                                                                                Context context3 = C55332de.A04;
                                                                                if (context3 != null && (displayManager = (DisplayManager) context3.getSystemService("display")) != null && (displays = displayManager.getDisplays()) != null) {
                                                                                    c1m910.A02("display_count", String.valueOf(displays.length));
                                                                                    Display display = displayManager.getDisplay(0);
                                                                                    if (display != null && (string = display.toString()) != null) {
                                                                                        c1m910.A02("default_display_info", string);
                                                                                        Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
                                                                                        if (hdrCapabilities != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                                                                                            int length6 = supportedHdrTypes.length;
                                                                                            c1m910.A02("hdr_supported", String.valueOf(C18O.A1U(length6, 1)));
                                                                                            c1m910.A02("hdr_type_count", String.valueOf(length6));
                                                                                            for (int i25 = 0; i25 < length6; i25++) {
                                                                                                int i26 = supportedHdrTypes[i25];
                                                                                                if (i26 == 1) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_DOLBY_VISION";
                                                                                                } else if (i26 == 2) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_HDR10";
                                                                                                } else if (i26 != 3) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = i26 != 4 ? "INVALID_HDR_TYPE" : "HDR_TYPE_HDR10_PLUS";
                                                                                                } else {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_HLG";
                                                                                                }
                                                                                                c1m910.A02(strA0k, str2);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c55332de.A03.Bfi(c1m910);
                                                                            }
                                                                        } catch (Error | Exception e102) {
                                                                            c55332de.A02.A00.softReport("MobileBoost", C18M.A00(857), e102);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        });
                                                    }

                                                    @Override // p000X.C4JA
                                                    public void A8k() {
                                                    }
                                                });
                                                if (AppStatusListener.A06 == null) {
                                                }
                                                if (c1ks.A00) {
                                                }
                                            }
                                            try {
                                                try {
                                                    i3 = c30121Mg.A00;
                                                    if (size3 > 0 || (size3 == 0 && size4 == 0)) {
                                                        z = true;
                                                    }
                                                    try {
                                                        C1KS c1ks2 = c29771Ks2.A07;
                                                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552));
                                                        String strBGD3 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36874119597326639L);
                                                        C1M9 c1m99 = new C1M9(null, 50, false);
                                                        c1m99.A02("event", "raw_optimization_json");
                                                        c1m99.A02("raw_optimization_json", strBGD3);
                                                        c1ks2.Bfi(c1m99);
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        c1ku.A00.softReport("MobileBoost", "InvalidConfigurationWithException", e);
                                                        if (c30121Mg2 != null) {
                                                        }
                                                        int size522 = sparseArray3.size();
                                                        c1m92 = c29781Kt.A03;
                                                        if (c1m92 != null) {
                                                        }
                                                        C1M9 c1m9822 = new C1M9(null, 1, false);
                                                        c1m9822.A02("event", "init_from_optimizations");
                                                        c29781Kt.A05 = c1m9822;
                                                        C02M.A05("MessengerOptimizationProvider.initializeOptimizations", -1706854876);
                                                        if (FbInjector.A02 != null) {
                                                        }
                                                        C24750yX.A0C(contextA00);
                                                        InterfaceC90234Iy interfaceC90234Iy322 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                        FbUserSession fbUserSession322 = C19p.A07;
                                                        C1BN.A06(interfaceC90234Iy322);
                                                        if (!c1kl2.A01.A00(5)) {
                                                        }
                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322723105885522L)) {
                                                        }
                                                        List<C4C9> list322 = c1kl2.A0E;
                                                        list322.add((C30161Mk) c1kl2.A04.A00.get());
                                                        list322.add((C30171Ml) c1kl2.A05.A00.get());
                                                        list322.add((C30181Mm) c1kl2.A06.A00.get());
                                                        list322.add((C30191Mn) c1kl2.A0F.getValue());
                                                        while (r12.hasNext()) {
                                                        }
                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312260565603017L)) {
                                                        }
                                                        c1kl2.A04(11, 719983200);
                                                        c1kl2.A04(11, 554175916);
                                                        c1kw = (C1KW) ((AbstractC90364Jq) c1kl2).A01.get(5505027);
                                                        if (c1kw != null) {
                                                        }
                                                        C02M.A00(533378936);
                                                        C29781Kt.A00(c29781Kt, c29781Kt.A05, null);
                                                        SparseArray sparseArray422 = c29771Ks2.A00;
                                                        size2 = sparseArray422.size();
                                                        int[] iArr222 = new int[size2];
                                                        while (i < size2) {
                                                        }
                                                        HashSet hashSet22 = new HashSet();
                                                        int i2222 = 0;
                                                        while (i < r7) {
                                                        }
                                                        while (i2 < size2) {
                                                        }
                                                        int[] iArr322 = new int[hashSet22.size()];
                                                        it = hashSet22.iterator();
                                                        while (it.hasNext()) {
                                                        }
                                                        c1kl2.A02 = iArr322;
                                                        c29771Ks2.A08 = true;
                                                        ((QuickPerformanceLogger) C272118f.A01(16494)).updateListenerMarkers();
                                                        if (c1ks.A00) {
                                                        }
                                                        c1kr.A00().post(new Runnable() { // from class: X.1Re
                                                            public static final String __redex_internal_original_name = "MobileBoostInitializer$1";

                                                            public RunnableC31101Re() {
                                                            }

                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                C29771Ks c29771Ks3 = c29771Ks;
                                                                for (int i23 : c29771Ks3.A05.A02) {
                                                                    C1KW c1kw2 = (C1KW) c29771Ks3.A00.get(i23);
                                                                    if (c1kw2 != null) {
                                                                        Iterator it4 = c1kw2.A01().iterator();
                                                                        while (it4.hasNext()) {
                                                                            C1M8 c1m82 = (C1M8) it4.next();
                                                                            try {
                                                                                C1KW.A00(c1kw2, c1m82);
                                                                            } catch (Error | Exception e102) {
                                                                                C1KU.A00(c1kw2.A05.A00, "BoosterInitializationWithException", e102, c1m82.A04);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        });
                                                        if (c1ko.A01()) {
                                                        }
                                                        ArrayList arrayList322 = new ArrayList();
                                                        arrayList322.add(c1kl2);
                                                        arrayList322.add(new C4JA(handlerA002) { // from class: X.1Rm
                                                            public final Handler A00;

                                                            public C31171Rm(Handler handlerA002) {
                                                                this.A00 = handlerA002;
                                                            }

                                                            @Override // p000X.C4JA
                                                            public void A8j() {
                                                                this.A00.post(new Runnable() { // from class: X.4xN
                                                                    public static final String __redex_internal_original_name = "AppStateAnalyticsListener$1";

                                                                    public RunnableC105514xN() {
                                                                    }

                                                                    public static long A00(int[] iArr4, double d) {
                                                                        int i23 = iArr4[1];
                                                                        int i24 = iArr4[0];
                                                                        return (i24 + ((int) ((i23 - i24) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                    }

                                                                    public static String A01(boolean z2) {
                                                                        String str;
                                                                        JSONArray jSONArray4 = new JSONArray();
                                                                        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                                            if (supportedTypes != null && supportedTypes.length != 0 && (str = supportedTypes[0]) != null && true == str.startsWith("video") && z2 == mediaCodecInfo.isEncoder()) {
                                                                                try {
                                                                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                    jSONObjectA15.put("name", mediaCodecInfo.getName());
                                                                                    jSONObjectA15.put("support_types", new JSONArray(mediaCodecInfo.getSupportedTypes()));
                                                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                                                        AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA15);
                                                                                    }
                                                                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                                                                    JSONArray jSONArray5 = new JSONArray();
                                                                                    JSONArray jSONArray6 = new JSONArray();
                                                                                    if (capabilitiesForType != null) {
                                                                                        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                                                                            jSONArray5.put(codecProfileLevel.profile);
                                                                                            jSONArray6.put(codecProfileLevel.level);
                                                                                        }
                                                                                    }
                                                                                    jSONObjectA15.put(AbstractC76793hO.A00(86), jSONArray5);
                                                                                    jSONObjectA15.put("levels", jSONArray6);
                                                                                    jSONArray4.put(jSONObjectA15);
                                                                                } catch (Throwable unused2) {
                                                                                }
                                                                            }
                                                                        }
                                                                        String string = jSONArray4.toString();
                                                                        return string == null ? "[]" : string;
                                                                    }

                                                                    public static String A02(boolean z2) {
                                                                        String[] strArr = {"video/hevc", "video/avc", "video/x-vnd.on2.vp9", "video/x-vnd.on2.vp8", "video/av01"};
                                                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                        for (int i23 = 0; i23 < 5; i23++) {
                                                                            String str = strArr[i23];
                                                                            try {
                                                                                JSONArray jSONArray4 = new JSONArray();
                                                                                for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                                    if (Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str) && z2 == mediaCodecInfo.isEncoder()) {
                                                                                        try {
                                                                                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                            jSONObjectA152.put("name", mediaCodecInfo.getName());
                                                                                            int i24 = Build.VERSION.SDK_INT;
                                                                                            if (i24 >= 29) {
                                                                                                AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA152);
                                                                                            }
                                                                                            for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                                                                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                                                                                if (capabilitiesForType != null) {
                                                                                                    A03(capabilitiesForType, jSONObjectA152);
                                                                                                    if (z2) {
                                                                                                        MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                                                                                        if (encoderCapabilities != null) {
                                                                                                            jSONObjectA152.put("complexity_range", encoderCapabilities.getComplexityRange());
                                                                                                            JSONArray jSONArray5 = new JSONArray();
                                                                                                            if (encoderCapabilities.isBitrateModeSupported(2)) {
                                                                                                                jSONArray5.put("CBR");
                                                                                                            }
                                                                                                            if (encoderCapabilities.isBitrateModeSupported(1)) {
                                                                                                                jSONArray5.put("VBR");
                                                                                                            }
                                                                                                            if (encoderCapabilities.isBitrateModeSupported(0)) {
                                                                                                                jSONArray5.put("CQ");
                                                                                                            }
                                                                                                            jSONObjectA152.put("bitrate_mode", jSONArray5);
                                                                                                            if (i24 >= 29) {
                                                                                                                A04(encoderCapabilities, jSONObjectA152);
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                                                                                        if (videoCapabilities != null) {
                                                                                                            jSONObjectA152.put("supported_frame_rates", videoCapabilities.getSupportedFrameRates());
                                                                                                            jSONObjectA152.put("bitrate_range", videoCapabilities.getBitrateRange());
                                                                                                            jSONObjectA152.put("supported_heights", videoCapabilities.getSupportedHeights());
                                                                                                            jSONObjectA152.put("supported_widths", videoCapabilities.getSupportedWidths());
                                                                                                            if (i24 >= 29) {
                                                                                                                AbstractC105534xP.A00(videoCapabilities, jSONObjectA152);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            jSONArray4.put(jSONObjectA152);
                                                                                        } catch (Throwable unused2) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                jSONObjectA15.put(str, jSONArray4);
                                                                            } catch (Throwable unused3) {
                                                                            }
                                                                        }
                                                                        return jSONObjectA15.toString();
                                                                    }

                                                                    public static void A03(MediaCodecInfo.CodecCapabilities codecCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                        jSONObject9.put("max_supported_instances", codecCapabilities.getMaxSupportedInstances());
                                                                    }

                                                                    public static void A04(MediaCodecInfo.EncoderCapabilities encoderCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                        jSONObject9.put("quality_range", encoderCapabilities.getQualityRange());
                                                                    }

                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
                                                                    /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
                                                                    @Override // java.lang.Runnable
                                                                    public void run() {
                                                                        ArrayList arrayListA0v;
                                                                        Map mapA03;
                                                                        long jA00;
                                                                        String str;
                                                                        DisplayManager displayManager;
                                                                        Display[] displays;
                                                                        String string;
                                                                        int[] supportedHdrTypes;
                                                                        String strA0k;
                                                                        String str2;
                                                                        File[] fileArrListFiles;
                                                                        Object objA15;
                                                                        C1KS c1ksA002 = C1KS.A00();
                                                                        while (true) {
                                                                            Queue queue = c1ksA002.A03;
                                                                            if (queue.isEmpty()) {
                                                                                break;
                                                                            }
                                                                            C1M9 c1m992 = (C1M9) queue.poll();
                                                                            if (c1m992 != null) {
                                                                                C1KS.A01(c1m992, C1L3.A00);
                                                                            }
                                                                        }
                                                                        List list4 = c1ksA002.A02;
                                                                        synchronized (list4) {
                                                                            arrayListA0v = AnonymousClass001.A0v(list4);
                                                                        }
                                                                        Iterator it4 = arrayListA0v.iterator();
                                                                        while (it4.hasNext()) {
                                                                            C55332de c55332de = (C55332de) it4.next();
                                                                            if (!c55332de.A00) {
                                                                                c55332de.A00 = true;
                                                                                try {
                                                                                    C4Ki c4Ki4 = c55332de.A01;
                                                                                    if (c4Ki4 != null && (mapA03 = c4Ki4.A03()) != null) {
                                                                                        C1M9 c1m910 = new C1M9(0, 45, true);
                                                                                        c1m910.A02("event", "cpu_boost_device_compatibility");
                                                                                        Iterator itA12 = AnonymousClass001.A12(mapA03);
                                                                                        while (itA12.hasNext()) {
                                                                                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                                            String strA0j = AnonymousClass001.A0j(entryA13);
                                                                                            String strA0i = AnonymousClass001.A0i(entryA13);
                                                                                            if (strA0i == null) {
                                                                                                strA0i = "no data";
                                                                                            }
                                                                                            c1m910.A02(strA0j, strA0i);
                                                                                        }
                                                                                        c1m910.A02("build_product", Build.PRODUCT);
                                                                                        c1m910.A02("build_model", Build.MODEL);
                                                                                        c1m910.A02("build_brand", Build.BRAND);
                                                                                        c1m910.A02("build_board", Build.BOARD);
                                                                                        c1m910.A02("build_device", Build.DEVICE);
                                                                                        c1m910.A02("build_manufacturer", Build.MANUFACTURER);
                                                                                        C1KY c1kyA00 = C1KY.A00();
                                                                                        c1m910.A02(C18M.A00(347), c1kyA00.A00);
                                                                                        String str3 = c1kyA00.A01;
                                                                                        c1m910.A02("chip_vendor", str3);
                                                                                        c1m910.A02(C18M.A00(2004), String.valueOf(AnonymousClass000.A00(257).equals(str3)));
                                                                                        c1m910.A02(C18M.A00(2006), String.valueOf("samsung".equals(str3)));
                                                                                        c1m910.A02(C18M.A00(2002), String.valueOf("mediatek".equals(str3)));
                                                                                        c1m910.A02(C18M.A00(2007), String.valueOf(AnonymousClass000.A00(146).equals(str3)));
                                                                                        c1m910.A02(C18M.A00(2000), String.valueOf(AnonymousClass000.A00(237).equals(str3)));
                                                                                        C29591Ka c29591Ka = C1KY.A00().A08;
                                                                                        c1m910.A01("cores", c29591Ka.A02);
                                                                                        c1m910.A02(C18M.A00(1440), String.valueOf(c29591Ka.A07));
                                                                                        if (c29591Ka.A07) {
                                                                                            c1m910.A01(C18M.A00(1466), A00(c29591Ka.A0C, 0.0d));
                                                                                            c1m910.A01(C18M.A00(1465), A00(c29591Ka.A0C, 1.0d));
                                                                                            c1m910.A01(C18M.A00(1030), A00(c29591Ka.A0A, 0.0d));
                                                                                            c1m910.A01(C18M.A00(1029), A00(c29591Ka.A0A, 1.0d));
                                                                                            c1m910.A01(C18M.A00(1464), c29591Ka.A03);
                                                                                            c1m910.A01("big_cores", c29591Ka.A00);
                                                                                            int i23 = c29591Ka.A05;
                                                                                            if (i23 != 0) {
                                                                                                c1m910.A01("mid_cores", i23);
                                                                                            }
                                                                                            c1m910.A01(C18M.A00(1467), c29591Ka.A04);
                                                                                            jA00 = c29591Ka.A01;
                                                                                            str = "big_index";
                                                                                        } else {
                                                                                            c1m910.A01("freq_min", A00(c29591Ka.A0B, 0.0d));
                                                                                            jA00 = A00(c29591Ka.A0B, 1.0d);
                                                                                            str = "freq_max";
                                                                                        }
                                                                                        c1m910.A01(str, jA00);
                                                                                        c1m910.A02("prebuild", String.valueOf(c29591Ka.A09));
                                                                                        c1m910.A02("video_decode", A01(false));
                                                                                        c1m910.A02("video_encode", A01(true));
                                                                                        c1m910.A02("format_decode", A02(false));
                                                                                        c1m910.A02("format_encode", A02(true));
                                                                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                        int i24 = 0;
                                                                                        String[] strArr = {"/vendor/etc/", "/etc", "/system/etc/"};
                                                                                        do {
                                                                                            File fileA0G = AnonymousClass001.A0G(strArr[i24]);
                                                                                            if (fileA0G.exists() && (fileArrListFiles = fileA0G.listFiles()) != null) {
                                                                                                for (File file : fileArrListFiles) {
                                                                                                    String name = file.getName();
                                                                                                    if (name.startsWith("media_codecs_performance") && name.endsWith(".xml")) {
                                                                                                        try {
                                                                                                            String canonicalPath = file.getCanonicalPath();
                                                                                                            jSONObjectA15.put(canonicalPath, "Start");
                                                                                                            if (file.canRead()) {
                                                                                                                objA15 = AnonymousClass001.A15();
                                                                                                                try {
                                                                                                                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                                                                                                    xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                                                                                                                    xmlPullParserNewPullParser.setInput(new FileReader(file));
                                                                                                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                    for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                                                                                                        if (eventType == 2) {
                                                                                                                            String name2 = xmlPullParserNewPullParser.getName();
                                                                                                                            if (name2.equals("MediaCodec")) {
                                                                                                                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(0);
                                                                                                                                jSONObjectA152.put("type", xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                                jSONObjectA152.put("limits", AnonymousClass001.A15());
                                                                                                                                objA15.put(attributeValue, jSONObjectA152);
                                                                                                                            } else if (name2.equals("Limit")) {
                                                                                                                                jSONObjectA152.getJSONObject("limits").put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                            }
                                                                                                                        } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("MediaCodec")) {
                                                                                                                            jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (Throwable unused2) {
                                                                                                                }
                                                                                                            } else {
                                                                                                                objA15 = "Can't Read";
                                                                                                            }
                                                                                                            jSONObjectA15.put(canonicalPath, objA15);
                                                                                                        } catch (Throwable unused3) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i24++;
                                                                                        } while (i24 < 3);
                                                                                        c1m910.A02("achievable_fps", jSONObjectA15.toString());
                                                                                        Context context3 = C55332de.A04;
                                                                                        if (context3 != null && (displayManager = (DisplayManager) context3.getSystemService("display")) != null && (displays = displayManager.getDisplays()) != null) {
                                                                                            c1m910.A02("display_count", String.valueOf(displays.length));
                                                                                            Display display = displayManager.getDisplay(0);
                                                                                            if (display != null && (string = display.toString()) != null) {
                                                                                                c1m910.A02("default_display_info", string);
                                                                                                Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
                                                                                                if (hdrCapabilities != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                                                                                                    int length6 = supportedHdrTypes.length;
                                                                                                    c1m910.A02("hdr_supported", String.valueOf(C18O.A1U(length6, 1)));
                                                                                                    c1m910.A02("hdr_type_count", String.valueOf(length6));
                                                                                                    for (int i25 = 0; i25 < length6; i25++) {
                                                                                                        int i26 = supportedHdrTypes[i25];
                                                                                                        if (i26 == 1) {
                                                                                                            strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                            str2 = "HDR_TYPE_DOLBY_VISION";
                                                                                                        } else if (i26 == 2) {
                                                                                                            strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                            str2 = "HDR_TYPE_HDR10";
                                                                                                        } else if (i26 != 3) {
                                                                                                            strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                            str2 = i26 != 4 ? "INVALID_HDR_TYPE" : "HDR_TYPE_HDR10_PLUS";
                                                                                                        } else {
                                                                                                            strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                            str2 = "HDR_TYPE_HLG";
                                                                                                        }
                                                                                                        c1m910.A02(strA0k, str2);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        c55332de.A03.Bfi(c1m910);
                                                                                    }
                                                                                } catch (Error | Exception e102) {
                                                                                    c55332de.A02.A00.softReport("MobileBoost", C18M.A00(857), e102);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                });
                                                            }

                                                            @Override // p000X.C4JA
                                                            public void A8k() {
                                                            }
                                                        });
                                                        if (AppStatusListener.A06 == null) {
                                                        }
                                                        if (c1ks.A00) {
                                                        }
                                                    }
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    i3 = 0;
                                                    c1ku.A00.softReport("MobileBoost", "InvalidConfigurationWithException", e);
                                                    if (c30121Mg2 != null) {
                                                    }
                                                    int size5222 = sparseArray3.size();
                                                    c1m92 = c29781Kt.A03;
                                                    if (c1m92 != null) {
                                                    }
                                                    C1M9 c1m98222 = new C1M9(null, 1, false);
                                                    c1m98222.A02("event", "init_from_optimizations");
                                                    c29781Kt.A05 = c1m98222;
                                                    C02M.A05("MessengerOptimizationProvider.initializeOptimizations", -1706854876);
                                                    if (FbInjector.A02 != null) {
                                                    }
                                                    C24750yX.A0C(contextA00);
                                                    InterfaceC90234Iy interfaceC90234Iy3222 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                    FbUserSession fbUserSession3222 = C19p.A07;
                                                    C1BN.A06(interfaceC90234Iy3222);
                                                    if (!c1kl2.A01.A00(5)) {
                                                    }
                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322723105885522L)) {
                                                    }
                                                    List<C4C9> list3222 = c1kl2.A0E;
                                                    list3222.add((C30161Mk) c1kl2.A04.A00.get());
                                                    list3222.add((C30171Ml) c1kl2.A05.A00.get());
                                                    list3222.add((C30181Mm) c1kl2.A06.A00.get());
                                                    list3222.add((C30191Mn) c1kl2.A0F.getValue());
                                                    while (r12.hasNext()) {
                                                    }
                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312260565603017L)) {
                                                    }
                                                    c1kl2.A04(11, 719983200);
                                                    c1kl2.A04(11, 554175916);
                                                    c1kw = (C1KW) ((AbstractC90364Jq) c1kl2).A01.get(5505027);
                                                    if (c1kw != null) {
                                                    }
                                                    C02M.A00(533378936);
                                                    C29781Kt.A00(c29781Kt, c29781Kt.A05, null);
                                                    SparseArray sparseArray4222 = c29771Ks2.A00;
                                                    size2 = sparseArray4222.size();
                                                    int[] iArr2222 = new int[size2];
                                                    while (i < size2) {
                                                    }
                                                    HashSet hashSet222 = new HashSet();
                                                    int i22222 = 0;
                                                    while (i < r7) {
                                                    }
                                                    while (i2 < size2) {
                                                    }
                                                    int[] iArr3222 = new int[hashSet222.size()];
                                                    it = hashSet222.iterator();
                                                    while (it.hasNext()) {
                                                    }
                                                    c1kl2.A02 = iArr3222;
                                                    c29771Ks2.A08 = true;
                                                    ((QuickPerformanceLogger) C272118f.A01(16494)).updateListenerMarkers();
                                                    if (c1ks.A00) {
                                                    }
                                                    c1kr.A00().post(new Runnable() { // from class: X.1Re
                                                        public static final String __redex_internal_original_name = "MobileBoostInitializer$1";

                                                        public RunnableC31101Re() {
                                                        }

                                                        @Override // java.lang.Runnable
                                                        public void run() {
                                                            C29771Ks c29771Ks3 = c29771Ks;
                                                            for (int i23 : c29771Ks3.A05.A02) {
                                                                C1KW c1kw2 = (C1KW) c29771Ks3.A00.get(i23);
                                                                if (c1kw2 != null) {
                                                                    Iterator it4 = c1kw2.A01().iterator();
                                                                    while (it4.hasNext()) {
                                                                        C1M8 c1m82 = (C1M8) it4.next();
                                                                        try {
                                                                            C1KW.A00(c1kw2, c1m82);
                                                                        } catch (Error | Exception e102) {
                                                                            C1KU.A00(c1kw2.A05.A00, "BoosterInitializationWithException", e102, c1m82.A04);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    });
                                                    if (c1ko.A01()) {
                                                    }
                                                    ArrayList arrayList3222 = new ArrayList();
                                                    arrayList3222.add(c1kl2);
                                                    arrayList3222.add(new C4JA(handlerA002) { // from class: X.1Rm
                                                        public final Handler A00;

                                                        public C31171Rm(Handler handlerA002) {
                                                            this.A00 = handlerA002;
                                                        }

                                                        @Override // p000X.C4JA
                                                        public void A8j() {
                                                            this.A00.post(new Runnable() { // from class: X.4xN
                                                                public static final String __redex_internal_original_name = "AppStateAnalyticsListener$1";

                                                                public RunnableC105514xN() {
                                                                }

                                                                public static long A00(int[] iArr4, double d) {
                                                                    int i23 = iArr4[1];
                                                                    int i24 = iArr4[0];
                                                                    return (i24 + ((int) ((i23 - i24) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                }

                                                                public static String A01(boolean z2) {
                                                                    String str;
                                                                    JSONArray jSONArray4 = new JSONArray();
                                                                    for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                                        if (supportedTypes != null && supportedTypes.length != 0 && (str = supportedTypes[0]) != null && true == str.startsWith("video") && z2 == mediaCodecInfo.isEncoder()) {
                                                                            try {
                                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                jSONObjectA15.put("name", mediaCodecInfo.getName());
                                                                                jSONObjectA15.put("support_types", new JSONArray(mediaCodecInfo.getSupportedTypes()));
                                                                                if (Build.VERSION.SDK_INT >= 29) {
                                                                                    AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA15);
                                                                                }
                                                                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                                                                JSONArray jSONArray5 = new JSONArray();
                                                                                JSONArray jSONArray6 = new JSONArray();
                                                                                if (capabilitiesForType != null) {
                                                                                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                                                                        jSONArray5.put(codecProfileLevel.profile);
                                                                                        jSONArray6.put(codecProfileLevel.level);
                                                                                    }
                                                                                }
                                                                                jSONObjectA15.put(AbstractC76793hO.A00(86), jSONArray5);
                                                                                jSONObjectA15.put("levels", jSONArray6);
                                                                                jSONArray4.put(jSONObjectA15);
                                                                            } catch (Throwable unused2) {
                                                                            }
                                                                        }
                                                                    }
                                                                    String string = jSONArray4.toString();
                                                                    return string == null ? "[]" : string;
                                                                }

                                                                public static String A02(boolean z2) {
                                                                    String[] strArr = {"video/hevc", "video/avc", "video/x-vnd.on2.vp9", "video/x-vnd.on2.vp8", "video/av01"};
                                                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                    for (int i23 = 0; i23 < 5; i23++) {
                                                                        String str = strArr[i23];
                                                                        try {
                                                                            JSONArray jSONArray4 = new JSONArray();
                                                                            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                                if (Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str) && z2 == mediaCodecInfo.isEncoder()) {
                                                                                    try {
                                                                                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                        jSONObjectA152.put("name", mediaCodecInfo.getName());
                                                                                        int i24 = Build.VERSION.SDK_INT;
                                                                                        if (i24 >= 29) {
                                                                                            AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA152);
                                                                                        }
                                                                                        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                                                                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                                                                            if (capabilitiesForType != null) {
                                                                                                A03(capabilitiesForType, jSONObjectA152);
                                                                                                if (z2) {
                                                                                                    MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                                                                                    if (encoderCapabilities != null) {
                                                                                                        jSONObjectA152.put("complexity_range", encoderCapabilities.getComplexityRange());
                                                                                                        JSONArray jSONArray5 = new JSONArray();
                                                                                                        if (encoderCapabilities.isBitrateModeSupported(2)) {
                                                                                                            jSONArray5.put("CBR");
                                                                                                        }
                                                                                                        if (encoderCapabilities.isBitrateModeSupported(1)) {
                                                                                                            jSONArray5.put("VBR");
                                                                                                        }
                                                                                                        if (encoderCapabilities.isBitrateModeSupported(0)) {
                                                                                                            jSONArray5.put("CQ");
                                                                                                        }
                                                                                                        jSONObjectA152.put("bitrate_mode", jSONArray5);
                                                                                                        if (i24 >= 29) {
                                                                                                            A04(encoderCapabilities, jSONObjectA152);
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                                                                                    if (videoCapabilities != null) {
                                                                                                        jSONObjectA152.put("supported_frame_rates", videoCapabilities.getSupportedFrameRates());
                                                                                                        jSONObjectA152.put("bitrate_range", videoCapabilities.getBitrateRange());
                                                                                                        jSONObjectA152.put("supported_heights", videoCapabilities.getSupportedHeights());
                                                                                                        jSONObjectA152.put("supported_widths", videoCapabilities.getSupportedWidths());
                                                                                                        if (i24 >= 29) {
                                                                                                            AbstractC105534xP.A00(videoCapabilities, jSONObjectA152);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        jSONArray4.put(jSONObjectA152);
                                                                                    } catch (Throwable unused2) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            jSONObjectA15.put(str, jSONArray4);
                                                                        } catch (Throwable unused3) {
                                                                        }
                                                                    }
                                                                    return jSONObjectA15.toString();
                                                                }

                                                                public static void A03(MediaCodecInfo.CodecCapabilities codecCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                    jSONObject9.put("max_supported_instances", codecCapabilities.getMaxSupportedInstances());
                                                                }

                                                                public static void A04(MediaCodecInfo.EncoderCapabilities encoderCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                    jSONObject9.put("quality_range", encoderCapabilities.getQualityRange());
                                                                }

                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
                                                                /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
                                                                @Override // java.lang.Runnable
                                                                public void run() {
                                                                    ArrayList arrayListA0v;
                                                                    Map mapA03;
                                                                    long jA00;
                                                                    String str;
                                                                    DisplayManager displayManager;
                                                                    Display[] displays;
                                                                    String string;
                                                                    int[] supportedHdrTypes;
                                                                    String strA0k;
                                                                    String str2;
                                                                    File[] fileArrListFiles;
                                                                    Object objA15;
                                                                    C1KS c1ksA002 = C1KS.A00();
                                                                    while (true) {
                                                                        Queue queue = c1ksA002.A03;
                                                                        if (queue.isEmpty()) {
                                                                            break;
                                                                        }
                                                                        C1M9 c1m992 = (C1M9) queue.poll();
                                                                        if (c1m992 != null) {
                                                                            C1KS.A01(c1m992, C1L3.A00);
                                                                        }
                                                                    }
                                                                    List list4 = c1ksA002.A02;
                                                                    synchronized (list4) {
                                                                        arrayListA0v = AnonymousClass001.A0v(list4);
                                                                    }
                                                                    Iterator it4 = arrayListA0v.iterator();
                                                                    while (it4.hasNext()) {
                                                                        C55332de c55332de = (C55332de) it4.next();
                                                                        if (!c55332de.A00) {
                                                                            c55332de.A00 = true;
                                                                            try {
                                                                                C4Ki c4Ki4 = c55332de.A01;
                                                                                if (c4Ki4 != null && (mapA03 = c4Ki4.A03()) != null) {
                                                                                    C1M9 c1m910 = new C1M9(0, 45, true);
                                                                                    c1m910.A02("event", "cpu_boost_device_compatibility");
                                                                                    Iterator itA12 = AnonymousClass001.A12(mapA03);
                                                                                    while (itA12.hasNext()) {
                                                                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                                        String strA0j = AnonymousClass001.A0j(entryA13);
                                                                                        String strA0i = AnonymousClass001.A0i(entryA13);
                                                                                        if (strA0i == null) {
                                                                                            strA0i = "no data";
                                                                                        }
                                                                                        c1m910.A02(strA0j, strA0i);
                                                                                    }
                                                                                    c1m910.A02("build_product", Build.PRODUCT);
                                                                                    c1m910.A02("build_model", Build.MODEL);
                                                                                    c1m910.A02("build_brand", Build.BRAND);
                                                                                    c1m910.A02("build_board", Build.BOARD);
                                                                                    c1m910.A02("build_device", Build.DEVICE);
                                                                                    c1m910.A02("build_manufacturer", Build.MANUFACTURER);
                                                                                    C1KY c1kyA00 = C1KY.A00();
                                                                                    c1m910.A02(C18M.A00(347), c1kyA00.A00);
                                                                                    String str3 = c1kyA00.A01;
                                                                                    c1m910.A02("chip_vendor", str3);
                                                                                    c1m910.A02(C18M.A00(2004), String.valueOf(AnonymousClass000.A00(257).equals(str3)));
                                                                                    c1m910.A02(C18M.A00(2006), String.valueOf("samsung".equals(str3)));
                                                                                    c1m910.A02(C18M.A00(2002), String.valueOf("mediatek".equals(str3)));
                                                                                    c1m910.A02(C18M.A00(2007), String.valueOf(AnonymousClass000.A00(146).equals(str3)));
                                                                                    c1m910.A02(C18M.A00(2000), String.valueOf(AnonymousClass000.A00(237).equals(str3)));
                                                                                    C29591Ka c29591Ka = C1KY.A00().A08;
                                                                                    c1m910.A01("cores", c29591Ka.A02);
                                                                                    c1m910.A02(C18M.A00(1440), String.valueOf(c29591Ka.A07));
                                                                                    if (c29591Ka.A07) {
                                                                                        c1m910.A01(C18M.A00(1466), A00(c29591Ka.A0C, 0.0d));
                                                                                        c1m910.A01(C18M.A00(1465), A00(c29591Ka.A0C, 1.0d));
                                                                                        c1m910.A01(C18M.A00(1030), A00(c29591Ka.A0A, 0.0d));
                                                                                        c1m910.A01(C18M.A00(1029), A00(c29591Ka.A0A, 1.0d));
                                                                                        c1m910.A01(C18M.A00(1464), c29591Ka.A03);
                                                                                        c1m910.A01("big_cores", c29591Ka.A00);
                                                                                        int i23 = c29591Ka.A05;
                                                                                        if (i23 != 0) {
                                                                                            c1m910.A01("mid_cores", i23);
                                                                                        }
                                                                                        c1m910.A01(C18M.A00(1467), c29591Ka.A04);
                                                                                        jA00 = c29591Ka.A01;
                                                                                        str = "big_index";
                                                                                    } else {
                                                                                        c1m910.A01("freq_min", A00(c29591Ka.A0B, 0.0d));
                                                                                        jA00 = A00(c29591Ka.A0B, 1.0d);
                                                                                        str = "freq_max";
                                                                                    }
                                                                                    c1m910.A01(str, jA00);
                                                                                    c1m910.A02("prebuild", String.valueOf(c29591Ka.A09));
                                                                                    c1m910.A02("video_decode", A01(false));
                                                                                    c1m910.A02("video_encode", A01(true));
                                                                                    c1m910.A02("format_decode", A02(false));
                                                                                    c1m910.A02("format_encode", A02(true));
                                                                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                    int i24 = 0;
                                                                                    String[] strArr = {"/vendor/etc/", "/etc", "/system/etc/"};
                                                                                    do {
                                                                                        File fileA0G = AnonymousClass001.A0G(strArr[i24]);
                                                                                        if (fileA0G.exists() && (fileArrListFiles = fileA0G.listFiles()) != null) {
                                                                                            for (File file : fileArrListFiles) {
                                                                                                String name = file.getName();
                                                                                                if (name.startsWith("media_codecs_performance") && name.endsWith(".xml")) {
                                                                                                    try {
                                                                                                        String canonicalPath = file.getCanonicalPath();
                                                                                                        jSONObjectA15.put(canonicalPath, "Start");
                                                                                                        if (file.canRead()) {
                                                                                                            objA15 = AnonymousClass001.A15();
                                                                                                            try {
                                                                                                                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                                                                                                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                                                                                                                xmlPullParserNewPullParser.setInput(new FileReader(file));
                                                                                                                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                                                                                                    if (eventType == 2) {
                                                                                                                        String name2 = xmlPullParserNewPullParser.getName();
                                                                                                                        if (name2.equals("MediaCodec")) {
                                                                                                                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(0);
                                                                                                                            jSONObjectA152.put("type", xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                            jSONObjectA152.put("limits", AnonymousClass001.A15());
                                                                                                                            objA15.put(attributeValue, jSONObjectA152);
                                                                                                                        } else if (name2.equals("Limit")) {
                                                                                                                            jSONObjectA152.getJSONObject("limits").put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                        }
                                                                                                                    } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("MediaCodec")) {
                                                                                                                        jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (Throwable unused2) {
                                                                                                            }
                                                                                                        } else {
                                                                                                            objA15 = "Can't Read";
                                                                                                        }
                                                                                                        jSONObjectA15.put(canonicalPath, objA15);
                                                                                                    } catch (Throwable unused3) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        i24++;
                                                                                    } while (i24 < 3);
                                                                                    c1m910.A02("achievable_fps", jSONObjectA15.toString());
                                                                                    Context context3 = C55332de.A04;
                                                                                    if (context3 != null && (displayManager = (DisplayManager) context3.getSystemService("display")) != null && (displays = displayManager.getDisplays()) != null) {
                                                                                        c1m910.A02("display_count", String.valueOf(displays.length));
                                                                                        Display display = displayManager.getDisplay(0);
                                                                                        if (display != null && (string = display.toString()) != null) {
                                                                                            c1m910.A02("default_display_info", string);
                                                                                            Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
                                                                                            if (hdrCapabilities != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                                                                                                int length6 = supportedHdrTypes.length;
                                                                                                c1m910.A02("hdr_supported", String.valueOf(C18O.A1U(length6, 1)));
                                                                                                c1m910.A02("hdr_type_count", String.valueOf(length6));
                                                                                                for (int i25 = 0; i25 < length6; i25++) {
                                                                                                    int i26 = supportedHdrTypes[i25];
                                                                                                    if (i26 == 1) {
                                                                                                        strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                        str2 = "HDR_TYPE_DOLBY_VISION";
                                                                                                    } else if (i26 == 2) {
                                                                                                        strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                        str2 = "HDR_TYPE_HDR10";
                                                                                                    } else if (i26 != 3) {
                                                                                                        strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                        str2 = i26 != 4 ? "INVALID_HDR_TYPE" : "HDR_TYPE_HDR10_PLUS";
                                                                                                    } else {
                                                                                                        strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                        str2 = "HDR_TYPE_HLG";
                                                                                                    }
                                                                                                    c1m910.A02(strA0k, str2);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    c55332de.A03.Bfi(c1m910);
                                                                                }
                                                                            } catch (Error | Exception e102) {
                                                                                c55332de.A02.A00.softReport("MobileBoost", C18M.A00(857), e102);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            });
                                                        }

                                                        @Override // p000X.C4JA
                                                        public void A8k() {
                                                        }
                                                    });
                                                    if (AppStatusListener.A06 == null) {
                                                    }
                                                    if (c1ks.A00) {
                                                    }
                                                }
                                            } catch (C79193m9 e13) {
                                                e = e13;
                                                i3 = e.version;
                                                c1ku.A00.softReport("MobileBoost", "InvalidConfigurationWithException", e);
                                                if (c30121Mg2 != null) {
                                                    it2 = c30121Mg2.A02.iterator();
                                                    while (it2.hasNext()) {
                                                    }
                                                    if (size3 > 0) {
                                                    }
                                                }
                                                int size52222 = sparseArray3.size();
                                                c1m92 = c29781Kt.A03;
                                                if (c1m92 != null) {
                                                }
                                                C1M9 c1m982222 = new C1M9(null, 1, false);
                                                c1m982222.A02("event", "init_from_optimizations");
                                                c29781Kt.A05 = c1m982222;
                                                C02M.A05("MessengerOptimizationProvider.initializeOptimizations", -1706854876);
                                                if (FbInjector.A02 != null) {
                                                }
                                                C24750yX.A0C(contextA00);
                                                InterfaceC90234Iy interfaceC90234Iy32222 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                FbUserSession fbUserSession32222 = C19p.A07;
                                                C1BN.A06(interfaceC90234Iy32222);
                                                if (!c1kl2.A01.A00(5)) {
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322723105885522L)) {
                                                }
                                                List<C4C9> list32222 = c1kl2.A0E;
                                                list32222.add((C30161Mk) c1kl2.A04.A00.get());
                                                list32222.add((C30171Ml) c1kl2.A05.A00.get());
                                                list32222.add((C30181Mm) c1kl2.A06.A00.get());
                                                list32222.add((C30191Mn) c1kl2.A0F.getValue());
                                                while (r12.hasNext()) {
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312260565603017L)) {
                                                }
                                                c1kl2.A04(11, 719983200);
                                                c1kl2.A04(11, 554175916);
                                                c1kw = (C1KW) ((AbstractC90364Jq) c1kl2).A01.get(5505027);
                                                if (c1kw != null) {
                                                }
                                                C02M.A00(533378936);
                                                C29781Kt.A00(c29781Kt, c29781Kt.A05, null);
                                                SparseArray sparseArray42222 = c29771Ks2.A00;
                                                size2 = sparseArray42222.size();
                                                int[] iArr22222 = new int[size2];
                                                while (i < size2) {
                                                }
                                                HashSet hashSet2222 = new HashSet();
                                                int i222222 = 0;
                                                while (i < r7) {
                                                }
                                                while (i2 < size2) {
                                                }
                                                int[] iArr32222 = new int[hashSet2222.size()];
                                                it = hashSet2222.iterator();
                                                while (it.hasNext()) {
                                                }
                                                c1kl2.A02 = iArr32222;
                                                c29771Ks2.A08 = true;
                                                ((QuickPerformanceLogger) C272118f.A01(16494)).updateListenerMarkers();
                                                if (c1ks.A00) {
                                                    c1m9.A01("markers_count", size2);
                                                    C29781Kt.A00(c29781Kt, c29781Kt.A04, null);
                                                }
                                                c1kr.A00().post(new Runnable() { // from class: X.1Re
                                                    public static final String __redex_internal_original_name = "MobileBoostInitializer$1";

                                                    public RunnableC31101Re() {
                                                    }

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        C29771Ks c29771Ks3 = c29771Ks;
                                                        for (int i23 : c29771Ks3.A05.A02) {
                                                            C1KW c1kw2 = (C1KW) c29771Ks3.A00.get(i23);
                                                            if (c1kw2 != null) {
                                                                Iterator it4 = c1kw2.A01().iterator();
                                                                while (it4.hasNext()) {
                                                                    C1M8 c1m82 = (C1M8) it4.next();
                                                                    try {
                                                                        C1KW.A00(c1kw2, c1m82);
                                                                    } catch (Error | Exception e102) {
                                                                        C1KU.A00(c1kw2.A05.A00, "BoosterInitializationWithException", e102, c1m82.A04);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                });
                                                if (c1ko.A01()) {
                                                }
                                                ArrayList arrayList32222 = new ArrayList();
                                                arrayList32222.add(c1kl2);
                                                arrayList32222.add(new C4JA(handlerA002) { // from class: X.1Rm
                                                    public final Handler A00;

                                                    public C31171Rm(Handler handlerA002) {
                                                        this.A00 = handlerA002;
                                                    }

                                                    @Override // p000X.C4JA
                                                    public void A8j() {
                                                        this.A00.post(new Runnable() { // from class: X.4xN
                                                            public static final String __redex_internal_original_name = "AppStateAnalyticsListener$1";

                                                            public RunnableC105514xN() {
                                                            }

                                                            public static long A00(int[] iArr4, double d) {
                                                                int i23 = iArr4[1];
                                                                int i24 = iArr4[0];
                                                                return (i24 + ((int) ((i23 - i24) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                            }

                                                            public static String A01(boolean z2) {
                                                                String str;
                                                                JSONArray jSONArray4 = new JSONArray();
                                                                for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                                    if (supportedTypes != null && supportedTypes.length != 0 && (str = supportedTypes[0]) != null && true == str.startsWith("video") && z2 == mediaCodecInfo.isEncoder()) {
                                                                        try {
                                                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                            jSONObjectA15.put("name", mediaCodecInfo.getName());
                                                                            jSONObjectA15.put("support_types", new JSONArray(mediaCodecInfo.getSupportedTypes()));
                                                                            if (Build.VERSION.SDK_INT >= 29) {
                                                                                AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA15);
                                                                            }
                                                                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                                                            JSONArray jSONArray5 = new JSONArray();
                                                                            JSONArray jSONArray6 = new JSONArray();
                                                                            if (capabilitiesForType != null) {
                                                                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                                                                    jSONArray5.put(codecProfileLevel.profile);
                                                                                    jSONArray6.put(codecProfileLevel.level);
                                                                                }
                                                                            }
                                                                            jSONObjectA15.put(AbstractC76793hO.A00(86), jSONArray5);
                                                                            jSONObjectA15.put("levels", jSONArray6);
                                                                            jSONArray4.put(jSONObjectA15);
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                    }
                                                                }
                                                                String string = jSONArray4.toString();
                                                                return string == null ? "[]" : string;
                                                            }

                                                            public static String A02(boolean z2) {
                                                                String[] strArr = {"video/hevc", "video/avc", "video/x-vnd.on2.vp9", "video/x-vnd.on2.vp8", "video/av01"};
                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                for (int i23 = 0; i23 < 5; i23++) {
                                                                    String str = strArr[i23];
                                                                    try {
                                                                        JSONArray jSONArray4 = new JSONArray();
                                                                        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                                            if (Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str) && z2 == mediaCodecInfo.isEncoder()) {
                                                                                try {
                                                                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                    jSONObjectA152.put("name", mediaCodecInfo.getName());
                                                                                    int i24 = Build.VERSION.SDK_INT;
                                                                                    if (i24 >= 29) {
                                                                                        AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA152);
                                                                                    }
                                                                                    for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                                                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                                                                        if (capabilitiesForType != null) {
                                                                                            A03(capabilitiesForType, jSONObjectA152);
                                                                                            if (z2) {
                                                                                                MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                                                                                if (encoderCapabilities != null) {
                                                                                                    jSONObjectA152.put("complexity_range", encoderCapabilities.getComplexityRange());
                                                                                                    JSONArray jSONArray5 = new JSONArray();
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(2)) {
                                                                                                        jSONArray5.put("CBR");
                                                                                                    }
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(1)) {
                                                                                                        jSONArray5.put("VBR");
                                                                                                    }
                                                                                                    if (encoderCapabilities.isBitrateModeSupported(0)) {
                                                                                                        jSONArray5.put("CQ");
                                                                                                    }
                                                                                                    jSONObjectA152.put("bitrate_mode", jSONArray5);
                                                                                                    if (i24 >= 29) {
                                                                                                        A04(encoderCapabilities, jSONObjectA152);
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                                                                                if (videoCapabilities != null) {
                                                                                                    jSONObjectA152.put("supported_frame_rates", videoCapabilities.getSupportedFrameRates());
                                                                                                    jSONObjectA152.put("bitrate_range", videoCapabilities.getBitrateRange());
                                                                                                    jSONObjectA152.put("supported_heights", videoCapabilities.getSupportedHeights());
                                                                                                    jSONObjectA152.put("supported_widths", videoCapabilities.getSupportedWidths());
                                                                                                    if (i24 >= 29) {
                                                                                                        AbstractC105534xP.A00(videoCapabilities, jSONObjectA152);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    jSONArray4.put(jSONObjectA152);
                                                                                } catch (Throwable unused2) {
                                                                                }
                                                                            }
                                                                        }
                                                                        jSONObjectA15.put(str, jSONArray4);
                                                                    } catch (Throwable unused3) {
                                                                    }
                                                                }
                                                                return jSONObjectA15.toString();
                                                            }

                                                            public static void A03(MediaCodecInfo.CodecCapabilities codecCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                jSONObject9.put("max_supported_instances", codecCapabilities.getMaxSupportedInstances());
                                                            }

                                                            public static void A04(MediaCodecInfo.EncoderCapabilities encoderCapabilities, JSONObject jSONObject9) throws JSONException {
                                                                jSONObject9.put("quality_range", encoderCapabilities.getQualityRange());
                                                            }

                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
                                                            /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                ArrayList arrayListA0v;
                                                                Map mapA03;
                                                                long jA00;
                                                                String str;
                                                                DisplayManager displayManager;
                                                                Display[] displays;
                                                                String string;
                                                                int[] supportedHdrTypes;
                                                                String strA0k;
                                                                String str2;
                                                                File[] fileArrListFiles;
                                                                Object objA15;
                                                                C1KS c1ksA002 = C1KS.A00();
                                                                while (true) {
                                                                    Queue queue = c1ksA002.A03;
                                                                    if (queue.isEmpty()) {
                                                                        break;
                                                                    }
                                                                    C1M9 c1m992 = (C1M9) queue.poll();
                                                                    if (c1m992 != null) {
                                                                        C1KS.A01(c1m992, C1L3.A00);
                                                                    }
                                                                }
                                                                List list4 = c1ksA002.A02;
                                                                synchronized (list4) {
                                                                    arrayListA0v = AnonymousClass001.A0v(list4);
                                                                }
                                                                Iterator it4 = arrayListA0v.iterator();
                                                                while (it4.hasNext()) {
                                                                    C55332de c55332de = (C55332de) it4.next();
                                                                    if (!c55332de.A00) {
                                                                        c55332de.A00 = true;
                                                                        try {
                                                                            C4Ki c4Ki4 = c55332de.A01;
                                                                            if (c4Ki4 != null && (mapA03 = c4Ki4.A03()) != null) {
                                                                                C1M9 c1m910 = new C1M9(0, 45, true);
                                                                                c1m910.A02("event", "cpu_boost_device_compatibility");
                                                                                Iterator itA12 = AnonymousClass001.A12(mapA03);
                                                                                while (itA12.hasNext()) {
                                                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                                    String strA0j = AnonymousClass001.A0j(entryA13);
                                                                                    String strA0i = AnonymousClass001.A0i(entryA13);
                                                                                    if (strA0i == null) {
                                                                                        strA0i = "no data";
                                                                                    }
                                                                                    c1m910.A02(strA0j, strA0i);
                                                                                }
                                                                                c1m910.A02("build_product", Build.PRODUCT);
                                                                                c1m910.A02("build_model", Build.MODEL);
                                                                                c1m910.A02("build_brand", Build.BRAND);
                                                                                c1m910.A02("build_board", Build.BOARD);
                                                                                c1m910.A02("build_device", Build.DEVICE);
                                                                                c1m910.A02("build_manufacturer", Build.MANUFACTURER);
                                                                                C1KY c1kyA00 = C1KY.A00();
                                                                                c1m910.A02(C18M.A00(347), c1kyA00.A00);
                                                                                String str3 = c1kyA00.A01;
                                                                                c1m910.A02("chip_vendor", str3);
                                                                                c1m910.A02(C18M.A00(2004), String.valueOf(AnonymousClass000.A00(257).equals(str3)));
                                                                                c1m910.A02(C18M.A00(2006), String.valueOf("samsung".equals(str3)));
                                                                                c1m910.A02(C18M.A00(2002), String.valueOf("mediatek".equals(str3)));
                                                                                c1m910.A02(C18M.A00(2007), String.valueOf(AnonymousClass000.A00(146).equals(str3)));
                                                                                c1m910.A02(C18M.A00(2000), String.valueOf(AnonymousClass000.A00(237).equals(str3)));
                                                                                C29591Ka c29591Ka = C1KY.A00().A08;
                                                                                c1m910.A01("cores", c29591Ka.A02);
                                                                                c1m910.A02(C18M.A00(1440), String.valueOf(c29591Ka.A07));
                                                                                if (c29591Ka.A07) {
                                                                                    c1m910.A01(C18M.A00(1466), A00(c29591Ka.A0C, 0.0d));
                                                                                    c1m910.A01(C18M.A00(1465), A00(c29591Ka.A0C, 1.0d));
                                                                                    c1m910.A01(C18M.A00(1030), A00(c29591Ka.A0A, 0.0d));
                                                                                    c1m910.A01(C18M.A00(1029), A00(c29591Ka.A0A, 1.0d));
                                                                                    c1m910.A01(C18M.A00(1464), c29591Ka.A03);
                                                                                    c1m910.A01("big_cores", c29591Ka.A00);
                                                                                    int i23 = c29591Ka.A05;
                                                                                    if (i23 != 0) {
                                                                                        c1m910.A01("mid_cores", i23);
                                                                                    }
                                                                                    c1m910.A01(C18M.A00(1467), c29591Ka.A04);
                                                                                    jA00 = c29591Ka.A01;
                                                                                    str = "big_index";
                                                                                } else {
                                                                                    c1m910.A01("freq_min", A00(c29591Ka.A0B, 0.0d));
                                                                                    jA00 = A00(c29591Ka.A0B, 1.0d);
                                                                                    str = "freq_max";
                                                                                }
                                                                                c1m910.A01(str, jA00);
                                                                                c1m910.A02("prebuild", String.valueOf(c29591Ka.A09));
                                                                                c1m910.A02("video_decode", A01(false));
                                                                                c1m910.A02("video_encode", A01(true));
                                                                                c1m910.A02("format_decode", A02(false));
                                                                                c1m910.A02("format_encode", A02(true));
                                                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                                                int i24 = 0;
                                                                                String[] strArr = {"/vendor/etc/", "/etc", "/system/etc/"};
                                                                                do {
                                                                                    File fileA0G = AnonymousClass001.A0G(strArr[i24]);
                                                                                    if (fileA0G.exists() && (fileArrListFiles = fileA0G.listFiles()) != null) {
                                                                                        for (File file : fileArrListFiles) {
                                                                                            String name = file.getName();
                                                                                            if (name.startsWith("media_codecs_performance") && name.endsWith(".xml")) {
                                                                                                try {
                                                                                                    String canonicalPath = file.getCanonicalPath();
                                                                                                    jSONObjectA15.put(canonicalPath, "Start");
                                                                                                    if (file.canRead()) {
                                                                                                        objA15 = AnonymousClass001.A15();
                                                                                                        try {
                                                                                                            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                                                                                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                                                                                                            xmlPullParserNewPullParser.setInput(new FileReader(file));
                                                                                                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                                                                                                if (eventType == 2) {
                                                                                                                    String name2 = xmlPullParserNewPullParser.getName();
                                                                                                                    if (name2.equals("MediaCodec")) {
                                                                                                                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(0);
                                                                                                                        jSONObjectA152.put("type", xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                        jSONObjectA152.put("limits", AnonymousClass001.A15());
                                                                                                                        objA15.put(attributeValue, jSONObjectA152);
                                                                                                                    } else if (name2.equals("Limit")) {
                                                                                                                        jSONObjectA152.getJSONObject("limits").put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                                    }
                                                                                                                } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("MediaCodec")) {
                                                                                                                    jSONObjectA152 = AnonymousClass001.A15();
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable unused2) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        objA15 = "Can't Read";
                                                                                                    }
                                                                                                    jSONObjectA15.put(canonicalPath, objA15);
                                                                                                } catch (Throwable unused3) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i24++;
                                                                                } while (i24 < 3);
                                                                                c1m910.A02("achievable_fps", jSONObjectA15.toString());
                                                                                Context context3 = C55332de.A04;
                                                                                if (context3 != null && (displayManager = (DisplayManager) context3.getSystemService("display")) != null && (displays = displayManager.getDisplays()) != null) {
                                                                                    c1m910.A02("display_count", String.valueOf(displays.length));
                                                                                    Display display = displayManager.getDisplay(0);
                                                                                    if (display != null && (string = display.toString()) != null) {
                                                                                        c1m910.A02("default_display_info", string);
                                                                                        Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
                                                                                        if (hdrCapabilities != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                                                                                            int length6 = supportedHdrTypes.length;
                                                                                            c1m910.A02("hdr_supported", String.valueOf(C18O.A1U(length6, 1)));
                                                                                            c1m910.A02("hdr_type_count", String.valueOf(length6));
                                                                                            for (int i25 = 0; i25 < length6; i25++) {
                                                                                                int i26 = supportedHdrTypes[i25];
                                                                                                if (i26 == 1) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_DOLBY_VISION";
                                                                                                } else if (i26 == 2) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_HDR10";
                                                                                                } else if (i26 != 3) {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = i26 != 4 ? "INVALID_HDR_TYPE" : "HDR_TYPE_HDR10_PLUS";
                                                                                                } else {
                                                                                                    strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i25), "]");
                                                                                                    str2 = "HDR_TYPE_HLG";
                                                                                                }
                                                                                                c1m910.A02(strA0k, str2);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c55332de.A03.Bfi(c1m910);
                                                                            }
                                                                        } catch (Error | Exception e102) {
                                                                            c55332de.A02.A00.softReport("MobileBoost", C18M.A00(857), e102);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        });
                                                    }

                                                    @Override // p000X.C4JA
                                                    public void A8k() {
                                                    }
                                                });
                                                if (AppStatusListener.A06 == null) {
                                                }
                                                if (c1ks.A00) {
                                                }
                                            }
                                            it2 = c30121Mg2.A02.iterator();
                                            while (it2.hasNext()) {
                                                c1ku.A00.softReport("MobileBoost", "InvalidConfigurationWithException", (Throwable) it2.next());
                                            }
                                            if (size3 > 0) {
                                                SparseArray sparseArray5 = c30121Mg2.A01;
                                                int[] iArrA014 = C1M8.A01();
                                                int i23 = 0;
                                                do {
                                                    int i24 = iArrA014[i23];
                                                    if (!c1kl2.A01.A00(i24) && c1ko.A02(i24) && (list = (List) sparseArray5.get(i24)) != null && !list.isEmpty() && (c4KiA00 = ((AbstractC90364Jq) c1kl2).A02.A00(i24)) != null && c4KiA00 != C1MH.A00) {
                                                        for (C1M8 c1m82 : list) {
                                                            AbstractC90364Jq.A01(c1kl2, c1m82.A03).A03(c1m82);
                                                        }
                                                    }
                                                    i23++;
                                                } while (i23 < 30);
                                            }
                                            int size522222 = sparseArray3.size();
                                            c1m92 = c29781Kt.A03;
                                            if (c1m92 != null) {
                                                c1m92.A01("optimizations_count", size3);
                                                c1m92.A01("blacklists_count", size522222);
                                                c1m92.A01("errors_count", size4);
                                                if (i3 > 0) {
                                                    c29781Kt.A03.A01(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, i3);
                                                }
                                                C29781Kt.A00(c29781Kt, c29781Kt.A03, !z ? (short) 87 : null);
                                            }
                                        }
                                        C1M9 c1m9822222 = new C1M9(null, 1, false);
                                        c1m9822222.A02("event", "init_from_optimizations");
                                        c29781Kt.A05 = c1m9822222;
                                        C02M.A05("MessengerOptimizationProvider.initializeOptimizations", -1706854876);
                                        try {
                                            Context contextA002 = FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02;
                                            C24750yX.A0C(contextA002);
                                            InterfaceC90234Iy interfaceC90234Iy322222 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                                            FbUserSession fbUserSession322222 = C19p.A07;
                                            C1BN.A06(interfaceC90234Iy322222);
                                            if (!c1kl2.A01.A00(5)) {
                                                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                                                if (mobileConfigUnsafeContext2.Ac4(36316426683952205L)) {
                                                    if (!((Boolean) c1kl2.A0G.getValue()).booleanValue()) {
                                                        j = ((Boolean) c1kl2.A0H.getValue()).booleanValue() ? 36311603437374909L : 36311603437505982L;
                                                    }
                                                    if (mobileConfigUnsafeContext2.Ac4(j)) {
                                                        c1kl2.A03(5505032);
                                                    }
                                                }
                                            }
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322723105885522L)) {
                                                List list4 = c1kl2.A0E;
                                                list4.add((C30131Mh) c1kl2.A09.A00.get());
                                                list4.add((C30141Mi) c1kl2.A08.A00.get());
                                                list4.add((C30151Mj) c1kl2.A07.A00.get());
                                            }
                                            List<C4C9> list322222 = c1kl2.A0E;
                                            list322222.add((C30161Mk) c1kl2.A04.A00.get());
                                            list322222.add((C30171Ml) c1kl2.A05.A00.get());
                                            list322222.add((C30181Mm) c1kl2.A06.A00.get());
                                            list322222.add((C30191Mn) c1kl2.A0F.getValue());
                                            for (C4C9 c4c9 : list322222) {
                                                List listA02 = c4c9.A02();
                                                if (listA02 != null) {
                                                    Iterator it4 = listA02.iterator();
                                                    while (it4.hasNext()) {
                                                        int iA08 = C18P.A08(it4);
                                                        C1KW c1kwA01 = AbstractC90364Jq.A01(c1kl2, iA08);
                                                        C1MI c1mi = new C1MI();
                                                        c1mi.A02 = 75;
                                                        c1mi.A00 = 5000;
                                                        c1kwA01.A03(new C1M8(c1mi, 1, iA08));
                                                    }
                                                }
                                                List<C1Mo> listA03 = c4c9.A03();
                                                if (listA03 != null) {
                                                    for (C1Mo c1Mo : listA03) {
                                                        AbstractC90364Jq.A02(c1kl2, 9, c1Mo.A00, c1Mo.A01);
                                                    }
                                                }
                                                List<C1Mo> listA05 = c4c9.A05();
                                                if (listA05 != null) {
                                                    for (C1Mo c1Mo2 : listA05) {
                                                        AbstractC90364Jq.A02(c1kl2, 6, c1Mo2.A00, c1Mo2.A01);
                                                    }
                                                }
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316426683952205L)) {
                                                    c1kl2.A0G.getValue();
                                                    boolean z2 = false;
                                                    if (((Boolean) c1kl2.A0H.getValue()).booleanValue() && c4c9.A08()) {
                                                        z2 = true;
                                                    }
                                                    List listA06 = c4c9.A06();
                                                    if (listA06 != null && z2) {
                                                        Iterator it5 = listA06.iterator();
                                                        while (it5.hasNext()) {
                                                            c1kl2.A03(C18P.A08(it5));
                                                        }
                                                    }
                                                }
                                                List<C1Mo> listA07 = c4c9.A07();
                                                if (listA07 != null) {
                                                    for (C1Mo c1Mo3 : listA07) {
                                                        AbstractC90364Jq.A02(c1kl2, 8, c1Mo3.A00, c1Mo3.A01);
                                                    }
                                                }
                                                List<C1Mo> listA04 = c4c9.A04();
                                                if (listA04 != null) {
                                                    for (C1Mo c1Mo4 : listA04) {
                                                        AbstractC90364Jq.A02(c1kl2, 26, c1Mo4.A00, c1Mo4.A01);
                                                    }
                                                }
                                                List listA00 = c4c9.A00();
                                                if (listA00 != null) {
                                                    Iterator it6 = listA00.iterator();
                                                    while (it6.hasNext()) {
                                                        c1kl2.A04(10, C18P.A08(it6));
                                                    }
                                                }
                                                List listA01 = c4c9.A01();
                                                if (listA01 != null) {
                                                    Iterator it7 = listA01.iterator();
                                                    while (it7.hasNext()) {
                                                        c1kl2.A04(15, C18P.A08(it7));
                                                    }
                                                }
                                            }
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312260565603017L)) {
                                                c1kl2.A04(7, 5505105);
                                            }
                                            c1kl2.A04(11, 719983200);
                                            c1kl2.A04(11, 554175916);
                                            c1kw = (C1KW) ((AbstractC90364Jq) c1kl2).A01.get(5505027);
                                            if (c1kw != null) {
                                                c1kw.A02(0);
                                            }
                                            C02M.A00(533378936);
                                            C29781Kt.A00(c29781Kt, c29781Kt.A05, null);
                                            SparseArray sparseArray422222 = c29771Ks2.A00;
                                            size2 = sparseArray422222.size();
                                            int[] iArr222222 = new int[size2];
                                            for (i = 0; i < size2; i++) {
                                                iArr222222[i] = sparseArray422222.keyAt(i);
                                            }
                                            HashSet hashSet22222 = new HashSet();
                                            int i2222222 = 0;
                                            for (int i25 : c1kl2.A02) {
                                                AnonymousClass001.A1J(hashSet22222, i25);
                                            }
                                            for (i2 = 0; i2 < size2; i2++) {
                                                hashSet22222.add(Integer.valueOf(iArr222222[i2]));
                                            }
                                            int[] iArr322222 = new int[hashSet22222.size()];
                                            it = hashSet22222.iterator();
                                            while (it.hasNext()) {
                                                iArr322222[i2222222] = ((Integer) it.next()).intValue();
                                                i2222222++;
                                            }
                                            c1kl2.A02 = iArr322222;
                                            c29771Ks2.A08 = true;
                                            ((QuickPerformanceLogger) C272118f.A01(16494)).updateListenerMarkers();
                                            if (c1ks.A00 && (c1m9 = c29781Kt.A04) != null) {
                                                c1m9.A01("markers_count", size2);
                                                C29781Kt.A00(c29781Kt, c29781Kt.A04, null);
                                            }
                                        } catch (Throwable th6) {
                                            C02M.A00(2126289031);
                                            throw th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    throw th7;
                                }
                            }
                            c1kr.A00().post(new Runnable() { // from class: X.1Re
                                public static final String __redex_internal_original_name = "MobileBoostInitializer$1";

                                public RunnableC31101Re() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    C29771Ks c29771Ks3 = c29771Ks;
                                    for (int i232 : c29771Ks3.A05.A02) {
                                        C1KW c1kw2 = (C1KW) c29771Ks3.A00.get(i232);
                                        if (c1kw2 != null) {
                                            Iterator it42 = c1kw2.A01().iterator();
                                            while (it42.hasNext()) {
                                                C1M8 c1m822 = (C1M8) it42.next();
                                                try {
                                                    C1KW.A00(c1kw2, c1m822);
                                                } catch (Error | Exception e102) {
                                                    C1KU.A00(c1kw2.A05.A00, "BoosterInitializationWithException", e102, c1m822.A04);
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                            if (c1ko.A01()) {
                                c29771Ks2.A07.A02.add(new C55332de(context2, C1KQ.A01.A00(1), c1kr.A01(), C1KS.A00()));
                            }
                            ArrayList arrayList322222 = new ArrayList();
                            arrayList322222.add(c1kl2);
                            arrayList322222.add(new C4JA(handlerA002) { // from class: X.1Rm
                                public final Handler A00;

                                public C31171Rm(Handler handlerA002) {
                                    this.A00 = handlerA002;
                                }

                                @Override // p000X.C4JA
                                public void A8j() {
                                    this.A00.post(new Runnable() { // from class: X.4xN
                                        public static final String __redex_internal_original_name = "AppStateAnalyticsListener$1";

                                        public RunnableC105514xN() {
                                        }

                                        public static long A00(int[] iArr4, double d) {
                                            int i232 = iArr4[1];
                                            int i242 = iArr4[0];
                                            return (i242 + ((int) ((i232 - i242) * d))) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                        }

                                        public static String A01(boolean z22) {
                                            String str;
                                            JSONArray jSONArray4 = new JSONArray();
                                            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                if (supportedTypes != null && supportedTypes.length != 0 && (str = supportedTypes[0]) != null && true == str.startsWith("video") && z22 == mediaCodecInfo.isEncoder()) {
                                                    try {
                                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                        jSONObjectA15.put("name", mediaCodecInfo.getName());
                                                        jSONObjectA15.put("support_types", new JSONArray(mediaCodecInfo.getSupportedTypes()));
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA15);
                                                        }
                                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                                        JSONArray jSONArray5 = new JSONArray();
                                                        JSONArray jSONArray6 = new JSONArray();
                                                        if (capabilitiesForType != null) {
                                                            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                                                jSONArray5.put(codecProfileLevel.profile);
                                                                jSONArray6.put(codecProfileLevel.level);
                                                            }
                                                        }
                                                        jSONObjectA15.put(AbstractC76793hO.A00(86), jSONArray5);
                                                        jSONObjectA15.put("levels", jSONArray6);
                                                        jSONArray4.put(jSONObjectA15);
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                            }
                                            String string = jSONArray4.toString();
                                            return string == null ? "[]" : string;
                                        }

                                        public static String A02(boolean z22) {
                                            String[] strArr = {"video/hevc", "video/avc", "video/x-vnd.on2.vp9", "video/x-vnd.on2.vp8", "video/av01"};
                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                            for (int i232 = 0; i232 < 5; i232++) {
                                                String str = strArr[i232];
                                                try {
                                                    JSONArray jSONArray4 = new JSONArray();
                                                    for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                                        if (Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str) && z22 == mediaCodecInfo.isEncoder()) {
                                                            try {
                                                                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                jSONObjectA152.put("name", mediaCodecInfo.getName());
                                                                int i242 = Build.VERSION.SDK_INT;
                                                                if (i242 >= 29) {
                                                                    AbstractC105534xP.A01(mediaCodecInfo, jSONObjectA152);
                                                                }
                                                                for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                                                    if (capabilitiesForType != null) {
                                                                        A03(capabilitiesForType, jSONObjectA152);
                                                                        if (z22) {
                                                                            MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                                                            if (encoderCapabilities != null) {
                                                                                jSONObjectA152.put("complexity_range", encoderCapabilities.getComplexityRange());
                                                                                JSONArray jSONArray5 = new JSONArray();
                                                                                if (encoderCapabilities.isBitrateModeSupported(2)) {
                                                                                    jSONArray5.put("CBR");
                                                                                }
                                                                                if (encoderCapabilities.isBitrateModeSupported(1)) {
                                                                                    jSONArray5.put("VBR");
                                                                                }
                                                                                if (encoderCapabilities.isBitrateModeSupported(0)) {
                                                                                    jSONArray5.put("CQ");
                                                                                }
                                                                                jSONObjectA152.put("bitrate_mode", jSONArray5);
                                                                                if (i242 >= 29) {
                                                                                    A04(encoderCapabilities, jSONObjectA152);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                                                            if (videoCapabilities != null) {
                                                                                jSONObjectA152.put("supported_frame_rates", videoCapabilities.getSupportedFrameRates());
                                                                                jSONObjectA152.put("bitrate_range", videoCapabilities.getBitrateRange());
                                                                                jSONObjectA152.put("supported_heights", videoCapabilities.getSupportedHeights());
                                                                                jSONObjectA152.put("supported_widths", videoCapabilities.getSupportedWidths());
                                                                                if (i242 >= 29) {
                                                                                    AbstractC105534xP.A00(videoCapabilities, jSONObjectA152);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                jSONArray4.put(jSONObjectA152);
                                                            } catch (Throwable unused2) {
                                                            }
                                                        }
                                                    }
                                                    jSONObjectA15.put(str, jSONArray4);
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            return jSONObjectA15.toString();
                                        }

                                        public static void A03(MediaCodecInfo.CodecCapabilities codecCapabilities, JSONObject jSONObject9) throws JSONException {
                                            jSONObject9.put("max_supported_instances", codecCapabilities.getMaxSupportedInstances());
                                        }

                                        public static void A04(MediaCodecInfo.EncoderCapabilities encoderCapabilities, JSONObject jSONObject9) throws JSONException {
                                            jSONObject9.put("quality_range", encoderCapabilities.getQualityRange());
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
                                        /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ArrayList arrayListA0v;
                                            Map mapA03;
                                            long jA00;
                                            String str;
                                            DisplayManager displayManager;
                                            Display[] displays;
                                            String string;
                                            int[] supportedHdrTypes;
                                            String strA0k;
                                            String str2;
                                            File[] fileArrListFiles;
                                            Object objA15;
                                            C1KS c1ksA002 = C1KS.A00();
                                            while (true) {
                                                Queue queue = c1ksA002.A03;
                                                if (queue.isEmpty()) {
                                                    break;
                                                }
                                                C1M9 c1m992 = (C1M9) queue.poll();
                                                if (c1m992 != null) {
                                                    C1KS.A01(c1m992, C1L3.A00);
                                                }
                                            }
                                            List list42 = c1ksA002.A02;
                                            synchronized (list42) {
                                                arrayListA0v = AnonymousClass001.A0v(list42);
                                            }
                                            Iterator it42 = arrayListA0v.iterator();
                                            while (it42.hasNext()) {
                                                C55332de c55332de = (C55332de) it42.next();
                                                if (!c55332de.A00) {
                                                    c55332de.A00 = true;
                                                    try {
                                                        C4Ki c4Ki4 = c55332de.A01;
                                                        if (c4Ki4 != null && (mapA03 = c4Ki4.A03()) != null) {
                                                            C1M9 c1m910 = new C1M9(0, 45, true);
                                                            c1m910.A02("event", "cpu_boost_device_compatibility");
                                                            Iterator itA12 = AnonymousClass001.A12(mapA03);
                                                            while (itA12.hasNext()) {
                                                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                String strA0j = AnonymousClass001.A0j(entryA13);
                                                                String strA0i = AnonymousClass001.A0i(entryA13);
                                                                if (strA0i == null) {
                                                                    strA0i = "no data";
                                                                }
                                                                c1m910.A02(strA0j, strA0i);
                                                            }
                                                            c1m910.A02("build_product", Build.PRODUCT);
                                                            c1m910.A02("build_model", Build.MODEL);
                                                            c1m910.A02("build_brand", Build.BRAND);
                                                            c1m910.A02("build_board", Build.BOARD);
                                                            c1m910.A02("build_device", Build.DEVICE);
                                                            c1m910.A02("build_manufacturer", Build.MANUFACTURER);
                                                            C1KY c1kyA00 = C1KY.A00();
                                                            c1m910.A02(C18M.A00(347), c1kyA00.A00);
                                                            String str3 = c1kyA00.A01;
                                                            c1m910.A02("chip_vendor", str3);
                                                            c1m910.A02(C18M.A00(2004), String.valueOf(AnonymousClass000.A00(257).equals(str3)));
                                                            c1m910.A02(C18M.A00(2006), String.valueOf("samsung".equals(str3)));
                                                            c1m910.A02(C18M.A00(2002), String.valueOf("mediatek".equals(str3)));
                                                            c1m910.A02(C18M.A00(2007), String.valueOf(AnonymousClass000.A00(146).equals(str3)));
                                                            c1m910.A02(C18M.A00(2000), String.valueOf(AnonymousClass000.A00(237).equals(str3)));
                                                            C29591Ka c29591Ka = C1KY.A00().A08;
                                                            c1m910.A01("cores", c29591Ka.A02);
                                                            c1m910.A02(C18M.A00(1440), String.valueOf(c29591Ka.A07));
                                                            if (c29591Ka.A07) {
                                                                c1m910.A01(C18M.A00(1466), A00(c29591Ka.A0C, 0.0d));
                                                                c1m910.A01(C18M.A00(1465), A00(c29591Ka.A0C, 1.0d));
                                                                c1m910.A01(C18M.A00(1030), A00(c29591Ka.A0A, 0.0d));
                                                                c1m910.A01(C18M.A00(1029), A00(c29591Ka.A0A, 1.0d));
                                                                c1m910.A01(C18M.A00(1464), c29591Ka.A03);
                                                                c1m910.A01("big_cores", c29591Ka.A00);
                                                                int i232 = c29591Ka.A05;
                                                                if (i232 != 0) {
                                                                    c1m910.A01("mid_cores", i232);
                                                                }
                                                                c1m910.A01(C18M.A00(1467), c29591Ka.A04);
                                                                jA00 = c29591Ka.A01;
                                                                str = "big_index";
                                                            } else {
                                                                c1m910.A01("freq_min", A00(c29591Ka.A0B, 0.0d));
                                                                jA00 = A00(c29591Ka.A0B, 1.0d);
                                                                str = "freq_max";
                                                            }
                                                            c1m910.A01(str, jA00);
                                                            c1m910.A02("prebuild", String.valueOf(c29591Ka.A09));
                                                            c1m910.A02("video_decode", A01(false));
                                                            c1m910.A02("video_encode", A01(true));
                                                            c1m910.A02("format_decode", A02(false));
                                                            c1m910.A02("format_encode", A02(true));
                                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                            int i242 = 0;
                                                            String[] strArr = {"/vendor/etc/", "/etc", "/system/etc/"};
                                                            do {
                                                                File fileA0G = AnonymousClass001.A0G(strArr[i242]);
                                                                if (fileA0G.exists() && (fileArrListFiles = fileA0G.listFiles()) != null) {
                                                                    for (File file : fileArrListFiles) {
                                                                        String name = file.getName();
                                                                        if (name.startsWith("media_codecs_performance") && name.endsWith(".xml")) {
                                                                            try {
                                                                                String canonicalPath = file.getCanonicalPath();
                                                                                jSONObjectA15.put(canonicalPath, "Start");
                                                                                if (file.canRead()) {
                                                                                    objA15 = AnonymousClass001.A15();
                                                                                    try {
                                                                                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                                                                        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                                                                                        xmlPullParserNewPullParser.setInput(new FileReader(file));
                                                                                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                                                        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                                                                            if (eventType == 2) {
                                                                                                String name2 = xmlPullParserNewPullParser.getName();
                                                                                                if (name2.equals("MediaCodec")) {
                                                                                                    String attributeValue = xmlPullParserNewPullParser.getAttributeValue(0);
                                                                                                    jSONObjectA152.put("type", xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                    jSONObjectA152.put("limits", AnonymousClass001.A15());
                                                                                                    objA15.put(attributeValue, jSONObjectA152);
                                                                                                } else if (name2.equals("Limit")) {
                                                                                                    jSONObjectA152.getJSONObject("limits").put(xmlPullParserNewPullParser.getAttributeValue(0), xmlPullParserNewPullParser.getAttributeValue(1));
                                                                                                }
                                                                                            } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("MediaCodec")) {
                                                                                                jSONObjectA152 = AnonymousClass001.A15();
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable unused2) {
                                                                                    }
                                                                                } else {
                                                                                    objA15 = "Can't Read";
                                                                                }
                                                                                jSONObjectA15.put(canonicalPath, objA15);
                                                                            } catch (Throwable unused3) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                i242++;
                                                            } while (i242 < 3);
                                                            c1m910.A02("achievable_fps", jSONObjectA15.toString());
                                                            Context context3 = C55332de.A04;
                                                            if (context3 != null && (displayManager = (DisplayManager) context3.getSystemService("display")) != null && (displays = displayManager.getDisplays()) != null) {
                                                                c1m910.A02("display_count", String.valueOf(displays.length));
                                                                Display display = displayManager.getDisplay(0);
                                                                if (display != null && (string = display.toString()) != null) {
                                                                    c1m910.A02("default_display_info", string);
                                                                    Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
                                                                    if (hdrCapabilities != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                                                                        int length6 = supportedHdrTypes.length;
                                                                        c1m910.A02("hdr_supported", String.valueOf(C18O.A1U(length6, 1)));
                                                                        c1m910.A02("hdr_type_count", String.valueOf(length6));
                                                                        for (int i252 = 0; i252 < length6; i252++) {
                                                                            int i26 = supportedHdrTypes[i252];
                                                                            if (i26 == 1) {
                                                                                strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i252), "]");
                                                                                str2 = "HDR_TYPE_DOLBY_VISION";
                                                                            } else if (i26 == 2) {
                                                                                strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i252), "]");
                                                                                str2 = "HDR_TYPE_HDR10";
                                                                            } else if (i26 != 3) {
                                                                                strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i252), "]");
                                                                                str2 = i26 != 4 ? "INVALID_HDR_TYPE" : "HDR_TYPE_HDR10_PLUS";
                                                                            } else {
                                                                                strA0k = AbstractC10760Rg.A0k("hdr_type[", String.valueOf(i252), "]");
                                                                                str2 = "HDR_TYPE_HLG";
                                                                            }
                                                                            c1m910.A02(strA0k, str2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c55332de.A03.Bfi(c1m910);
                                                        }
                                                    } catch (Error | Exception e102) {
                                                        c55332de.A02.A00.softReport("MobileBoost", C18M.A00(857), e102);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                }

                                @Override // p000X.C4JA
                                public void A8k() {
                                }
                            });
                            if (AppStatusListener.A06 == null) {
                                AppStatusListener.A06 = new AppStatusListener(context2, handlerA002, arrayList322222);
                            }
                            if (c1ks.A00) {
                                C29781Kt.A00(c29781Kt, c29781Kt.A02, null);
                            }
                        }
                    }
                }
            }
        }, 0L);
    }

    public void A00(int i, int i2) {
        C1KW c1kwA05 = this.A01.A05(i);
        Iterator it = c1kwA05.A01().iterator();
        while (it.hasNext()) {
            C1M8 c1m8 = (C1M8) it.next();
            Set set = c1m8.A02;
            if (set == null || !set.contains(Integer.valueOf(i2))) {
                C48K c48kA00 = C1KW.A00(c1kwA05, c1m8);
                try {
                    if (c48kA00.A07(false)) {
                        c1kwA05.A04.A00(c48kA00, c1kwA05.A01, i2, false);
                    }
                } catch (Error | Exception e) {
                    C1KU c1ku = c1kwA05.A05;
                    c1ku.A03(c48kA00, e);
                    c1ku.A02(c48kA00);
                }
            }
        }
    }
}
