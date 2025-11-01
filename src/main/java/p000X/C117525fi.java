package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5fi */
/* loaded from: classes4.dex */
public final class C117525fi {
    public final C47P A0B = (C47P) C272118f.A01(98421);
    public final C117535fj A09 = (C117535fj) C272118f.A01(68786);
    public final C117545fk A08 = (C117545fk) C272118f.A01(66321);
    public final C273418w A03 = C273318u.A00(65539);
    public final C273418w A02 = C273518x.A00(131825);
    public final C273418w A01 = C273518x.A00(66187);
    public final C273418w A04 = C273518x.A00(100476);
    public final C273418w A05 = C273518x.A00(81927);
    public final C1ZI A0A = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
    public final C273418w A06 = C273318u.A00(67575);
    public final C273418w A07 = C273518x.A00(67574);
    public final C273418w A00 = C273518x.A00(65725);
    public final C110965Ii A0C = new C110965Ii((InterfaceC12540aG) new C271818c(16518).get());

    public static C117535fj A00(C126135wd c126135wd, C126165wg c126165wg, String str, String str2, String str3) {
        c126165wg.A00(str, str2, "Failure", str3);
        return (C117535fj) c126135wd.A07.A00.get();
    }

    public static final String A01(AbstractC38141kx abstractC38141kx, String str) {
        String strA0J = null;
        if (abstractC38141kx == null) {
            return null;
        }
        if (abstractC38141kx.A0d(str) && (strA0J = C0FA.A0J(abstractC38141kx.A0G(str), null)) != null && !AbstractC18130li.A0Q(strA0J)) {
            return strA0J;
        }
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        return abstractC38141kxA0G != null ? C0FA.A0J(abstractC38141kxA0G.A0G(str), null) : strA0J;
    }

    public static final void A02(String str, String str2, String str3) {
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("PUSH", 3479803);
        interfaceC09250JqACl.A8c("ERROR_MESSAGE", "Push processing content optimizer");
        interfaceC09250JqACl.A8c("NOTIF_ID", str);
        interfaceC09250JqACl.A8c("PUSH_PARAM_NAME", str2);
        if (str3 != null) {
            interfaceC09250JqACl.A8c("ERROR_MESSAGE", str3);
        }
        interfaceC09250JqACl.report();
    }

    /* JADX WARN: Code restructure failed: missing block: B:1313:0x10df, code lost:
    
        if (r10.Ac4(36325463295285763L) != false) goto L1314;
     */
    /* JADX WARN: Removed duplicated region for block: B:1244:0x0ea8  */
    /* JADX WARN: Removed duplicated region for block: B:1266:0x0fa1  */
    /* JADX WARN: Removed duplicated region for block: B:1267:0x0fa3  */
    /* JADX WARN: Removed duplicated region for block: B:1269:0x0faa  */
    /* JADX WARN: Removed duplicated region for block: B:1376:0x1299  */
    /* JADX WARN: Removed duplicated region for block: B:1445:0x1503  */
    /* JADX WARN: Removed duplicated region for block: B:1453:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1475:0x10f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1503:0x05f4 A[EDGE_INSN: B:1503:0x05f4->B:969:0x05f4 BREAK  A[LOOP:6: B:899:0x03be->B:1505:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0123 A[Catch: JSONException -> 0x0137, TRY_ENTER, TryCatch #7 {JSONException -> 0x0137, blocks: (B:790:0x0114, B:793:0x0123, B:794:0x0126, B:796:0x012e, B:797:0x0133), top: B:1467:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:796:0x012e A[Catch: JSONException -> 0x0137, TryCatch #7 {JSONException -> 0x0137, blocks: (B:790:0x0114, B:793:0x0123, B:794:0x0126, B:796:0x012e, B:797:0x0133), top: B:1467:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:802:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:837:0x01ee A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:838:0x01f9 A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:844:0x0211 A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:847:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x0258 A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:854:0x0296 A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:875:0x02dd A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:911:0x03fa A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:932:0x044d A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:968:0x05e2 A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:971:0x061f A[Catch: all -> 0x14d7, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:974:0x0635 A[Catch: all -> 0x14d7, TRY_LEAVE, TryCatch #8 {, blocks: (B:828:0x01ca, B:830:0x01d2, B:832:0x01db, B:835:0x01e6, B:837:0x01ee, B:844:0x0211, B:849:0x0226, B:851:0x0258, B:852:0x0274, B:854:0x0296, B:856:0x029c, B:860:0x02a4, B:861:0x02a8, B:870:0x02ce, B:873:0x02d8, B:864:0x02b3, B:866:0x02b8, B:869:0x02c1, B:875:0x02dd, B:877:0x02e9, B:878:0x02f1, B:881:0x02f9, B:883:0x0302, B:885:0x031e, B:886:0x0324, B:887:0x032a, B:889:0x0334, B:891:0x033a, B:893:0x0340, B:894:0x0352, B:896:0x0393, B:898:0x03b0, B:899:0x03be, B:901:0x03c4, B:903:0x03dd, B:904:0x03e1, B:906:0x03e7, B:908:0x03ed, B:909:0x03f1, B:911:0x03fa, B:916:0x040d, B:922:0x0424, B:924:0x0429, B:926:0x042f, B:928:0x043d, B:925:0x042c, B:969:0x05f4, B:971:0x061f, B:972:0x0622, B:974:0x0635, B:975:0x0639, B:976:0x063f, B:977:0x0652, B:979:0x0658, B:981:0x066e, B:982:0x0676, B:983:0x067c, B:984:0x068f, B:986:0x0695, B:988:0x06a3, B:930:0x0447, B:932:0x044d, B:934:0x045a, B:936:0x0463, B:938:0x0469, B:940:0x0478, B:941:0x049f, B:943:0x04a6, B:945:0x04b7, B:946:0x04be, B:950:0x04cf, B:952:0x04d5, B:953:0x04f9, B:954:0x0507, B:955:0x0549, B:957:0x054f, B:996:0x06d2, B:997:0x06eb, B:958:0x0566, B:960:0x0588, B:961:0x059a, B:962:0x05a0, B:964:0x05c2, B:965:0x05c8, B:967:0x05cf, B:968:0x05e2, B:991:0x06a9, B:993:0x06c5, B:994:0x06cb, B:848:0x021f, B:838:0x01f9, B:841:0x0203, B:827:0x01c6), top: B:1469:0x01c6, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:995:0x06d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(Context context, Intent intent, FbUserSession fbUserSession) throws JSONException {
        EnumC110885Ia enumC110885IaValueOf;
        final C117545fk c117545fk;
        AbstractC38141kx abstractC38141kxA0F;
        C105504xM c105504xM;
        boolean z;
        C126135wd c126135wd;
        boolean z2;
        String strA0J;
        String strA0q;
        String str;
        C1OD c1od;
        C62112rg c62112rgA00;
        String str2;
        AbstractC38141kx abstractC38141kx;
        C186418px c186418px;
        C186418px c186418pxA00;
        AbstractC38141kx abstractC38141kx2;
        String str3;
        String strA0J2;
        String strA0J3;
        String strA0J4;
        String strA0J5;
        String strA0J6;
        String strA0J7;
        Long lValueOf;
        String string;
        StringBuilder sbA0n;
        C126185wj c126185wj;
        boolean zContainsKey;
        List listA0t;
        String[] strArrA1b;
        char c;
        StringBuilder sbA0k;
        AbstractC38141kx abstractC38141kxA0G;
        C2L6 c2l6;
        String strA0q2;
        String strA0r;
        C2L6 c2l62;
        String strA0r2;
        boolean z3;
        C62112rg c62112rgA0K;
        C62112rg c62112rgA0K2;
        Long lA0g;
        List listA0t2;
        int length;
        String strName;
        boolean z4;
        JSONObject jSONObject;
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A04.A00;
        ((C5RE) c0m4.get()).A01(null, "processIntent", null);
        C1ZI c1zi = this.A0A;
        c1zi.Bet("notif_processing", "Process push intent");
        if (intent == null) {
            C62112rg c62112rgA0A = C18O.A0A(C117535fj.A00(this.A09), "notif_abnormal");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("type", "null_intent");
                c62112rgA0A.Beo();
            }
            AbstractC58892l4.A01();
            c1zi.Bet("notif_processing", "Null push intent");
            return;
        }
        int intExtra = intent.getIntExtra("notif_instance_key", intent.hashCode());
        C0M4 c0m42 = this.A05.A00;
        ((C110905Ic) c0m42.get()).A07(intExtra, "will_decrypt_payload");
        PushInfraMetaData pushInfraMetaData = (PushInfraMetaData) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("push_infra_meta_data", PushInfraMetaData.class) : intent.getParcelableExtra("push_infra_meta_data"));
        PushInfraMetaData pushInfraMetaData2 = pushInfraMetaData;
        if (pushInfraMetaData == null) {
            pushInfraMetaData2 = new PushInfraMetaData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        C126115wb c126115wbA0B = ((C186188pa) this.A03.A00.get()).A0B(intExtra);
        c126115wbA0B.A01(C0RG.A00);
        String stringExtra = intent.getStringExtra("push_content");
        String stringExtra2 = intent.getStringExtra("push_source");
        if (stringExtra2 != null) {
            enumC110885IaValueOf = EnumC110885Ia.valueOf(stringExtra2);
            String strName2 = enumC110885IaValueOf != null ? enumC110885IaValueOf.name() : null;
            String stringExtra3 = intent.getStringExtra("extra_notification_id");
            if (stringExtra != null && stringExtra.length() != 0) {
                try {
                    jSONObject = new JSONObject(stringExtra);
                    if (jSONObject.has("title")) {
                        jSONObject.put("title", "****");
                    }
                    if (jSONObject.has("message")) {
                        jSONObject.put("message", "****");
                    }
                    jSONObject.toString();
                } catch (JSONException e) {
                    C18960nH.A0J("NotificationLogUtil", "JsonException occurred during string redaction", e);
                }
            }
            c117545fk = this.A08;
            if (c117545fk.A02) {
                c117545fk.A00.A04(new InterfaceC75293co() { // from class: X.3OV
                    {
                        ((C0Js) C273418w.A0D(this.A00.A01)).now();
                    }
                });
            }
            c126115wbA0B.A03("push_source", strName2);
            if (stringExtra == null) {
                try {
                    abstractC38141kxA0F = this.A0B.A0F(stringExtra);
                } catch (IOException unused) {
                    C62112rg c62112rgA0A2 = C18O.A0A(C117535fj.A00(this.A09), "notif_abnormal");
                    if (c62112rgA0A2.isSampled()) {
                        AbstractC93744aC.A1B(c62112rgA0A2, "type", "invalid_json", strName2);
                        c62112rgA0A2.A7f("debug_info", stringExtra);
                        c62112rgA0A2.Beo();
                    }
                }
                if (abstractC38141kxA0F == null || abstractC38141kxA0F == (c105504xM = C105504xM.A00)) {
                    C62112rg c62112rgA0A3 = C18O.A0A(C117535fj.A00(this.A09), "notif_abnormal");
                    if (c62112rgA0A3.isSampled()) {
                        AbstractC93764aE.A0w(c62112rgA0A3, "null_content", stringExtra, strName2);
                    }
                    c126115wbA0B.A04("is_content_null", stringExtra3, pushInfraMetaData2.A0E, strName2, (short) 3);
                } else {
                    String strA01 = A01(abstractC38141kxA0F, "pnid");
                    if (strA01 != null && strA01.length() != 0) {
                        c126115wbA0B.A03("pnid", strA01);
                    }
                    long longExtra = intent.getLongExtra("push_arrived_timestamp", 0L);
                    C28051Cd c28051Cd = C126135wd.A0A;
                    if (abstractC38141kxA0F.A0d("ep") || abstractC38141kxA0F.A0d("ez")) {
                        z = true;
                        c126135wd = (C126135wd) this.A02.A00.get();
                        synchronized (c126135wd) {
                            byte[] bArrA00 = null;
                            c186418pxA00 = null;
                            c186418pxA00 = null;
                            String strName3 = enumC110885IaValueOf != null ? enumC110885IaValueOf.name() : null;
                            if (!abstractC38141kxA0F.A0d("ep") && !abstractC38141kxA0F.A0d("ez")) {
                                z2 = false;
                                if (abstractC38141kxA0F.A0d("eb")) {
                                }
                                if (abstractC38141kxA0F.A0d("pnid")) {
                                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0F.A0G("params");
                                    strA0J = abstractC38141kxA0G2 == null ? null : C0FA.A0J(abstractC38141kxA0G2.A0G("pnid"), null);
                                } else {
                                    strA0J = C0FA.A0J(abstractC38141kxA0F.A0G("pnid"), null);
                                }
                                if (stringExtra3 != null) {
                                    AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0F.A0G("params");
                                    strA0q = abstractC38141kxA0G3 == null ? null : AbstractC93744aC.A0q(abstractC38141kxA0G3, "d", null);
                                } else {
                                    strA0q = stringExtra3;
                                }
                                c126135wd.A02.A00.get();
                                c126135wd.A01.A00.get();
                                str = pushInfraMetaData2.A0E;
                                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                                C24750yX.A0G(interfaceC12540aGA0K, 0);
                                c1od = C1OD.A02;
                                c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA0K, c1od, "cnp_push_notif_delivered");
                                if (c62112rgA00.isSampled()) {
                                    c62112rgA00.A7f("pnid", strA0J);
                                    c62112rgA00.A7f("ndid", strA0q);
                                    c62112rgA00.A7f("pi_nid", str);
                                    c62112rgA00.A7f("fb_push_source", strName3);
                                    c62112rgA00.Beo();
                                }
                                C272118f.A01(68642);
                                if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131091).A00.get())).Ac4(36324965078947874L)) {
                                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                                    if (qPLInstance == null) {
                                        qPLInstance = QuickPerformanceLoggerProvider.A01;
                                    }
                                    int iOrdinal = enumC110885IaValueOf != null ? enumC110885IaValueOf.ordinal() : -100;
                                    if (qPLInstance.isMarkerOn(498075280, iOrdinal)) {
                                        z4 = true;
                                    } else {
                                        qPLInstance.markerStart(498075280, iOrdinal);
                                        if (enumC110885IaValueOf == null || (strName = enumC110885IaValueOf.name()) == null) {
                                            strName = XplatRemoteAsset.UNKNOWN;
                                        }
                                        qPLInstance.markerAnnotate(498075280, iOrdinal, Property.SYMBOL_Z_ORDER_SOURCE, strName);
                                        qPLInstance.markerPoint(498075280, iOrdinal, "no_client_received");
                                        z4 = false;
                                    }
                                    qPLInstance.markerPoint(498075280, iOrdinal, "delivered_v2");
                                    qPLInstance.markerEnd(498075280, iOrdinal, z4 ? (short) 2 : (short) 3);
                                }
                                if (z2) {
                                    str2 = null;
                                    abstractC38141kx = abstractC38141kxA0F;
                                } else {
                                    String str4 = (String) c126135wd.A08.A00.get();
                                    if (str4 == null) {
                                        str4 = ((FbUserSessionImpl) C1BN.A03()).A00;
                                    }
                                    if (str4.length() == 0) {
                                        str4 = ConstantsKt.CAMERA_ID_FRONT;
                                    }
                                    if (abstractC38141kxA0F.A0d("ki")) {
                                        String strA0J8 = C0FA.A0J(abstractC38141kxA0F.A0G("ki"), null);
                                        if (strA0J8 == null || strA0J8.length() == 0) {
                                            C62112rg c62112rgA0A4 = C18O.A0A(C117535fj.A00(A00(c126135wd, C126135wd.A01(c126135wd), "key id exist, but is null or empty", strA0J, strName3)), "notif_abnormal");
                                            if (c62112rgA0A4.isSampled()) {
                                                AbstractC93764aE.A0w(c62112rgA0A4, "invalid_key_id", "key id exist, but is null or empty", strName3);
                                            }
                                            c186418px = C126135wd.A00(c126135wd, str4);
                                        } else {
                                            Long lA0g2 = AbstractC18180ln.A0g(strA0J8);
                                            if (lA0g2 == null) {
                                                C126135wd.A01(c126135wd).A00("fail to parse key id string to long", strA0J, "Failure", strName3);
                                                c186418px = C126135wd.A00(c126135wd, str4);
                                            } else {
                                                C0M4 c0m43 = c126135wd.A04.A00;
                                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m43.get();
                                                long jLongValue = lA0g2.longValue();
                                                String strValueOf = String.valueOf(jLongValue);
                                                C28051Cd c28051Cd2 = AbstractC28041Cc.A04;
                                                C4JC c4jcA06 = c28051Cd2.A06("e2ee/").A06("keys/").A06(str4).A06("/").A06(strValueOf);
                                                C24750yX.A0C(c4jcA06);
                                                String strBGH = fbSharedPreferences.BGH((C28051Cd) c4jcA06);
                                                if (strBGH == null && (strBGH = C18N.A0R(c0m43).BGH(C18O.A0K(c28051Cd2.A06("e2ee/").A06("latest_success_key_id/"), strValueOf))) == null) {
                                                    Iterator it = C18N.A0R(c0m43).AvC(C126135wd.A0A).iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            break;
                                                        }
                                                        C28051Cd c28051Cd3 = (C28051Cd) it.next();
                                                        String strA012 = c28051Cd3.A01();
                                                        C24750yX.A0C(strA012);
                                                        List listA0x = AbstractC93744aC.A0x(strA012, "/", 0);
                                                        if (!listA0x.isEmpty()) {
                                                            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                                            while (listIteratorA0z.hasPrevious()) {
                                                                if (C18P.A09(listIteratorA0z) != 0) {
                                                                    listA0t2 = C18P.A0t(listA0x, listIteratorA0z);
                                                                    break;
                                                                }
                                                            }
                                                            listA0t2 = C17700kr.A00;
                                                            String[] strArrA1b2 = C18N.A1b(listA0t2, 0);
                                                            length = strArrA1b2.length;
                                                            if (length != 0) {
                                                                break;
                                                            }
                                                            String str5 = strArrA1b2[length - 1];
                                                            int length2 = str5.length() - 1;
                                                            int i = 0;
                                                            boolean z5 = false;
                                                            while (i <= length2) {
                                                                int i2 = length2;
                                                                if (!z5) {
                                                                    i2 = i;
                                                                }
                                                                boolean z6 = C24750yX.A00(str5.charAt(i2), 32) <= 0;
                                                                if (z5) {
                                                                    if (!z6) {
                                                                        break;
                                                                    } else {
                                                                        length2--;
                                                                    }
                                                                } else if (z6) {
                                                                    i++;
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                            }
                                                            if (C24750yX.areEqual(AbstractC93754aD.A0o(length2, i, str5), strValueOf)) {
                                                                strBGH = C18N.A0R(c0m43).BGH(c28051Cd3);
                                                                if (strBGH != null) {
                                                                }
                                                            }
                                                        } else {
                                                            listA0t2 = C17700kr.A00;
                                                            String[] strArrA1b22 = C18N.A1b(listA0t2, 0);
                                                            length = strArrA1b22.length;
                                                            if (length != 0) {
                                                            }
                                                        }
                                                    }
                                                    if (strBGH.length() != 0) {
                                                    }
                                                    C117535fj c117535fjA00 = A00(c126135wd, C126135wd.A01(c126135wd), "failed to locate encryption key", strA0J, strName3);
                                                    String strValueOf2 = String.valueOf(enumC110885IaValueOf);
                                                    C28051Cd c28051Cd4 = C126135wd.A0A;
                                                    C24750yX.A0G(c28051Cd4, 3);
                                                    c62112rgA0K = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fjA00), "notif_abnormal");
                                                    if (c62112rgA0K.isSampled()) {
                                                    }
                                                    c62112rgA0K2 = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fjA00), "notif_debug");
                                                    if (c62112rgA0K2.isSampled()) {
                                                    }
                                                    lA0g = AbstractC18180ln.A0g(str4);
                                                    if (lA0g != null) {
                                                        c186418pxA00 = C126135wd.A00(c126135wd, str4);
                                                    }
                                                } else {
                                                    if (strBGH.length() != 0) {
                                                        String strA0J9 = C0FA.A0J(abstractC38141kxA0F.A0G("ez"), null);
                                                        if (strA0J9 == null) {
                                                            strA0J9 = AbstractC93744aC.A0q(abstractC38141kxA0F, "ep", null);
                                                            z3 = false;
                                                            if (strA0J9 == null) {
                                                                C126135wd.A01(c126135wd).A00("encrypted payload is null or empty", strA0J, "Failure", strName3);
                                                                c186418px = C126135wd.A00(c126135wd, str4);
                                                            }
                                                        } else {
                                                            z3 = true;
                                                        }
                                                        if (strA0J9.length() != 0) {
                                                            String strA0J10 = C0FA.A0J(abstractC38141kxA0F.A0G("eb"), null);
                                                            if (longExtra > 0) {
                                                                ((C35261ff) C126135wd.A01(c126135wd).A01.A00.get()).A02("push_notif_pre_decrypt_time_ms", ((C0Js) c126135wd.A05.A00.get()).now() - longExtra, "core_counters");
                                                            }
                                                            long jNanoTime = System.nanoTime();
                                                            try {
                                                                C0M4 c0m44 = c126135wd.A03.A00;
                                                                byte[] bArrA002 = ((L9I) c0m44.get()).A00(strA0J9, strBGH, z3);
                                                                str2 = bArrA002 != null ? new String(bArrA002, AnonymousClass062.A05) : null;
                                                                bArrA00 = ((L9I) c0m44.get()).A00(strA0J10, strBGH, z3);
                                                                if (str2 == null || str2.length() == 0) {
                                                                    C117535fj c117535fjA002 = A00(c126135wd, C126135wd.A01(c126135wd), "decrypted payload is null or empty", strA0J, strName3);
                                                                    String strValueOf3 = String.valueOf(enumC110885IaValueOf);
                                                                    C62112rg c62112rgA0K3 = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fjA002), "notif_abnormal");
                                                                    if (c62112rgA0K3.isSampled()) {
                                                                        AbstractC93764aE.A0w(c62112rgA0K3, "fail_to_decrypt", strA0J9, strValueOf3);
                                                                    }
                                                                    c186418px = C126135wd.A00(c126135wd, str4);
                                                                } else {
                                                                    ((C35261ff) C126135wd.A01(c126135wd).A01.A00.get()).A02("push_notif_decrypt_time_ms", TimeUnit.MILLISECONDS.convert(System.nanoTime() - jNanoTime, TimeUnit.NANOSECONDS), "core_counters");
                                                                    try {
                                                                        AbstractC38141kx abstractC38141kxA0F2 = ((C47P) c126135wd.A06.A00.get()).A0F(str2);
                                                                        C24750yX.A0K(abstractC38141kxA0F2, "null cannot be cast to non-null type com.fasterxml.jackson.databind.node.ObjectNode");
                                                                        C2L6 c2l63 = (C2L6) abstractC38141kxA0F2;
                                                                        c2l63.A0r("pnid", strA0J);
                                                                        C4JC c4jcA062 = c28051Cd2.A06("e2ee/").A06("latest_success_key_id/").A06(strValueOf);
                                                                        C24750yX.A0C(c4jcA062);
                                                                        C28051Cd c28051Cd5 = (C28051Cd) c4jcA062;
                                                                        C4JC c4jcA063 = c28051Cd2.A06("e2ee/").A06("latest_success_key_id/");
                                                                        C24750yX.A0C(c4jcA063);
                                                                        for (C28051Cd c28051Cd6 : ((FbSharedPreferences) c0m43.get()).AvC((C28051Cd) c4jcA063)) {
                                                                            C48c c48cEdit = ((FbSharedPreferences) c0m43.get()).edit();
                                                                            c48cEdit.Co4(c28051Cd6);
                                                                            c48cEdit.commit();
                                                                        }
                                                                        C48c c48cEdit2 = ((FbSharedPreferences) c0m43.get()).edit();
                                                                        c48cEdit2.CkF(c28051Cd5, strBGH);
                                                                        c48cEdit2.commit();
                                                                        C126135wd.A01(c126135wd).A00(null, strA0J, "Success", strName3);
                                                                        abstractC38141kx = c2l63;
                                                                    } catch (IOException unused2) {
                                                                        C117535fj c117535fjA003 = A00(c126135wd, C126135wd.A01(c126135wd), "failed to parse decrypted json payload", strA0J, strName3);
                                                                        String strValueOf4 = String.valueOf(enumC110885IaValueOf);
                                                                        C62112rg c62112rgA0K4 = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fjA003), "notif_abnormal");
                                                                        if (c62112rgA0K4.isSampled()) {
                                                                            AbstractC93744aC.A1B(c62112rgA0K4, "type", "invalid_json_after_decryption", strValueOf4);
                                                                            c62112rgA0K4.A7f("debug_info", str2);
                                                                            c62112rgA0K4.Beo();
                                                                        }
                                                                        c186418px = C126135wd.A00(c126135wd, str4);
                                                                    }
                                                                }
                                                            } catch (Exception e2) {
                                                                C126135wd.A01(c126135wd).A00(e2.getMessage(), strA0J, "Failure", strName3);
                                                                c186418px = C126135wd.A00(c126135wd, str4);
                                                            }
                                                        }
                                                    }
                                                    C117535fj c117535fjA004 = A00(c126135wd, C126135wd.A01(c126135wd), "failed to locate encryption key", strA0J, strName3);
                                                    String strValueOf22 = String.valueOf(enumC110885IaValueOf);
                                                    C28051Cd c28051Cd42 = C126135wd.A0A;
                                                    C24750yX.A0G(c28051Cd42, 3);
                                                    c62112rgA0K = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fjA004), "notif_abnormal");
                                                    if (c62112rgA0K.isSampled()) {
                                                        AbstractC93764aE.A0w(c62112rgA0K, "fail_to_get_encryption_key", strA0J8, strValueOf22);
                                                    }
                                                    c62112rgA0K2 = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fjA004), "notif_debug");
                                                    if (c62112rgA0K2.isSampled()) {
                                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                        try {
                                                            jSONObjectA15.put("keyId", strA0J8);
                                                        } catch (JSONException unused3) {
                                                        }
                                                        Set setAvC = C273418w.A0B(c117535fjA004.A01).AvC(c28051Cd42);
                                                        JSONArray jSONArray = new JSONArray();
                                                        Iterator it2 = setAvC.iterator();
                                                        while (it2.hasNext()) {
                                                            String strA013 = ((C4JC) it2.next()).A01();
                                                            C24750yX.A0C(strA013);
                                                            String[] strArrA1M = AbstractC93764aE.A1M(strA013, "/", 0);
                                                            int length3 = strArrA1M.length;
                                                            if (length3 != 0) {
                                                                jSONArray.put(strArrA1M[length3 - 1]);
                                                            }
                                                        }
                                                        try {
                                                            jSONObjectA15.put("prefKeys", jSONArray);
                                                        } catch (JSONException unused4) {
                                                        }
                                                        c62112rgA0K2.A7f("type", "fail_to_get_encryption_key");
                                                        AbstractC93744aC.A1B(c62112rgA0K2, "debug_info", jSONObjectA15.toString(), strValueOf22);
                                                        c62112rgA0K2.Beo();
                                                    }
                                                    lA0g = AbstractC18180ln.A0g(str4);
                                                    if (lA0g != null && (jLongValue >> 8) == ((lA0g.longValue() << 8) >> 8)) {
                                                        c186418pxA00 = C126135wd.A00(c126135wd, str4);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        C62112rg c62112rgA0A5 = C18O.A0A(C117535fj.A00(A00(c126135wd, C126135wd.A01(c126135wd), "no key id in the payload", strA0J, strName3)), "notif_abnormal");
                                        if (c62112rgA0A5.isSampled()) {
                                            AbstractC93764aE.A0w(c62112rgA0A5, "invalid_key_id", "no key id in the payload", strName3);
                                        }
                                        c186418px = C126135wd.A00(c126135wd, str4);
                                    }
                                    c186418pxA00 = c186418px;
                                }
                                c186418px = new C186418px(abstractC38141kx, str2, bArrA00);
                                c186418pxA00 = c186418px;
                            }
                            z2 = true;
                            if (abstractC38141kxA0F.A0d("pnid")) {
                            }
                            if (stringExtra3 != null) {
                            }
                            c126135wd.A02.A00.get();
                            c126135wd.A01.A00.get();
                            str = pushInfraMetaData2.A0E;
                            InterfaceC12540aG interfaceC12540aGA0K2 = AbstractC93754aD.A0K();
                            C24750yX.A0G(interfaceC12540aGA0K2, 0);
                            c1od = C1OD.A02;
                            c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA0K2, c1od, "cnp_push_notif_delivered");
                            if (c62112rgA00.isSampled()) {
                            }
                            C272118f.A01(68642);
                            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131091).A00.get())).Ac4(36324965078947874L)) {
                            }
                            if (z2) {
                            }
                            c186418px = new C186418px(abstractC38141kx, str2, bArrA00);
                            c186418pxA00 = c186418px;
                        }
                        if (c186418pxA00 != null) {
                            abstractC38141kx2 = (AbstractC38141kx) c186418pxA00.A01;
                            if (abstractC38141kx2 != null && (c2l6 = (C2L6) abstractC38141kx2.A0G("params")) != null) {
                                String strA014 = A01(abstractC38141kx2, "PushNotifID");
                                String strA015 = A01(abstractC38141kx2, "type");
                                if (c2l6.A0d("p_o")) {
                                    String strA0L = c2l6.A0G("p_o").A0L();
                                    C24750yX.A0F(strA0L);
                                    C24750yX.A0G(strA0L, 0);
                                    if (AbstractC18130li.A04(strA0L, 'i', 0) >= 0 && strA014 != null && strA014.length() > 0) {
                                        String strA00 = AbstractC44809L6o.A00(57);
                                        String strA0L2 = c2l6.A0d(strA00) ? c2l6.A0G(strA00).A0L() : "";
                                        C24750yX.A0F(strA0L2);
                                        if (strA0L2.length() > 0) {
                                            try {
                                                C47P c47p = (C47P) C272118f.A01(98421);
                                                AbstractC38141kx abstractC38141kxA0F3 = c47p.A0F(strA0L2);
                                                C24750yX.A0F(abstractC38141kxA0F3);
                                                if ((abstractC38141kxA0F3 instanceof C2L6) && abstractC38141kxA0F3.A0d("d") && (strA0r2 = AbstractC93754aD.A0r((c2l62 = (C2L6) abstractC38141kxA0F3), "d")) != null && strA0r2.length() == 0) {
                                                    c2l62.A0r("d", strA014);
                                                    c2l6.A0r(strA00, c47p.A0T(abstractC38141kxA0F3));
                                                } else {
                                                    A02(strA014, strA00, null);
                                                }
                                            } catch (Exception e3) {
                                                A02(strA014, strA00, e3.getMessage());
                                            }
                                        } else {
                                            A02(strA014, strA00, "empty log node");
                                        }
                                    }
                                    if ((AbstractC18130li.A04(strA0L, 't', 0) >= 0 || AbstractC18130li.A04(strA0L, 'T', 0) >= 0) && strA015 != null && strA015.length() > 0) {
                                        if (c2l6.A0d("notif_type") && (strA0r = AbstractC93754aD.A0r(c2l6, "notif_type")) != null && strA0r.length() == 0) {
                                            c2l6.A0r("notif_type", strA015);
                                        } else {
                                            A02(strA015, "notif_type", null);
                                        }
                                        if (AbstractC18130li.A04(strA0L, 'T', 0) >= 0) {
                                            if (!c2l6.A0d("collapse_key") || (strA0q2 = AbstractC93744aC.A0q(c2l6, "collapse_key", null)) == null || strA0q2.startsWith(strA015)) {
                                                A02(strA015, "collapse_key", null);
                                            } else {
                                                c2l6.A0r("collapse_key", AbstractC10760Rg.A0Z(strA015, strA0q2));
                                            }
                                        }
                                    }
                                    if (AbstractC18130li.A04(strA0L, 'u', 0) >= 0 && !abstractC38141kx2.A0d("unread_count") && (abstractC38141kx2 instanceof C2L6)) {
                                        ((C2L6) abstractC38141kx2).A0n("unread_count", 0);
                                    }
                                }
                            }
                            str3 = c186418pxA00.A02;
                        } else {
                            abstractC38141kx2 = null;
                            str3 = null;
                        }
                        if (FbInjector.A02 == null) {
                            FbInjector.A00();
                        }
                        if (AbstractC272018e.A05(66263) == TriState.YES) {
                            c126115wbA0B.A03("decrypted_payload", str3);
                        }
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168296415058167L)) {
                            C126165wg c126165wg = (C126165wg) C272118f.A01(68785);
                            if (strA01 == null || AbstractC18130li.A0Q(strA01)) {
                                strA01 = A01(abstractC38141kx2, "pnid");
                            }
                            if (stringExtra3 == null || AbstractC18130li.A0Q(stringExtra3)) {
                                stringExtra3 = A01(abstractC38141kx2, "d");
                            }
                            A01(abstractC38141kx2, "i");
                            A01(abstractC38141kx2, "target_uid");
                            int intExtra2 = intent.getIntExtra("notif_priority", -1);
                            int intExtra3 = intent.getIntExtra("original_notif_priority", -1);
                            C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), c1od, "push_notif_arrived");
                            C28061Ce c28061CeA06 = C28061Ce.A01.A03(AbstractC83223tV.A1K, ((FbUserSessionImpl) fbUserSession).A00).A06("ARRIVE");
                            C0M4 c0m45 = c126165wg.A02.A00;
                            long jAxM = ((FbSharedPreferences) c0m45.get()).AxM(c28061CeA06, 0L) + 1;
                            C48c c48cEdit3 = ((FbSharedPreferences) c0m45.get()).edit();
                            c48cEdit3.CkB(c28061CeA06, jAxM);
                            c48cEdit3.commit();
                            ((C35261ff) c126165wg.A01.A00.get()).A00(AbstractC10760Rg.A0Z(z ? "Encrypted" : "Decrypted", "_push_notification_arrived"));
                            if (c62112rgA002.isSampled()) {
                                c62112rgA002.A5N("is_encrypted", Boolean.valueOf(z));
                                c62112rgA002.A7f("ndid", stringExtra3);
                                c62112rgA002.A7f("pnid", strA01);
                                c62112rgA002.A7f("pi_nid", str);
                                c62112rgA002.A7f(Property.SYMBOL_Z_ORDER_SOURCE, strName2);
                                c62112rgA002.A6X("event_timestamp", Long.valueOf(((InterfaceC17960lN) c126165wg.A00.A00.get()).now()));
                                c62112rgA002.A6X("local_counter", Long.valueOf(jAxM));
                                c62112rgA002.A6X("priority", Long.valueOf(intExtra2));
                                c62112rgA002.A6X("original_oriority", Long.valueOf(intExtra3));
                                c62112rgA002.A6X("priority_diff", Long.valueOf(intExtra2 - intExtra3));
                                c62112rgA002.Beo();
                            }
                        }
                        if (abstractC38141kx2 == null || abstractC38141kx2 == c105504xM) {
                            C62112rg c62112rgA0A6 = C18O.A0A(C117535fj.A00(this.A09), "notif_abnormal");
                            if (c62112rgA0A6.isSampled()) {
                                AbstractC93764aE.A0w(c62112rgA0A6, "null_content", stringExtra, strName2);
                            }
                            c126115wbA0B.A04("is_content_null_after_decryption", stringExtra3, str, strName2, (short) 3);
                        } else {
                            c126115wbA0B.A03("notif_type", C0FA.A0J(abstractC38141kx2.A0G("type"), null));
                            if (c186418pxA00 != null) {
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343668924622971L)) {
                                    if (NES.A00.A00(context, c186418pxA00, this.A0C, pushInfraMetaData2)) {
                                        return;
                                    }
                                }
                                ((C110905Ic) c0m42.get()).A07(intExtra, "decrypted_payload");
                                C5v7 c5v7 = (C5v7) this.A06.A00.get();
                                long jNextInt = new Random().nextInt();
                                AbstractC38141kx abstractC38141kx3 = (AbstractC38141kx) c186418pxA00.A01;
                                C24750yX.A0K(abstractC38141kx3, "null cannot be cast to non-null type com.fasterxml.jackson.databind.node.ObjectNode");
                                C2L6 c2l64 = (C2L6) abstractC38141kx3;
                                c2l64.A0o("flow_id", jNextInt);
                                AbstractC38141kx abstractC38141kxA0G4 = c2l64.A0G("params");
                                C0M4 c0m46 = this.A07.A00;
                                c0m46.get();
                                MetricIdentifiers metricIdentifiers = abstractC38141kxA0G4 == null ? new MetricIdentifiers(null, null, null, null, null) : new MetricIdentifiers(null, C0FA.A0J(abstractC38141kxA0G4.A0G("log_voip_transaction_id"), null), null, null, C0FA.A0J(abstractC38141kxA0G4.A0G("log_voip_msg_type"), null));
                                c0m46.get();
                                String stringExtra4 = intent.getStringExtra("push_source");
                                if (stringExtra4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c5v7.A08(metricIdentifiers, C125785w0.A00(EnumC110885Ia.valueOf(stringExtra4)), "trigger_source_push_notification", jNextInt);
                                C06S c06s = new C06S();
                                c06s.A00("push_notif_id", abstractC38141kxA0G4.A0d("PushNotifID") ? abstractC38141kxA0G4.A0G("PushNotifID").A0L() : "MISSING");
                                c06s.A00("from_background", ((C1GO) this.A00.A00.get()).A0J() ? ConstantsKt.CAMERA_ID_FRONT : ConstantsKt.CAMERA_ID_BACK);
                                c5v7.A07(c06s, "push_data_processor", jNextInt);
                                NotificationType notificationType = NotificationType.A6O;
                                if (notificationType.A00(C0FA.A0J(c2l64.A0G("type"), null))) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    String str6 = metricIdentifiers.transactionId;
                                    if (str6 != null) {
                                        linkedHashMap.put("transaction_id", str6);
                                    }
                                    String str7 = metricIdentifiers.messageType;
                                    if (str7 != null) {
                                        linkedHashMap.put("message_type", str7);
                                    }
                                    AbstractC78323kT.A00(EnumC78313kS.A0i, null, null, null, linkedHashMap);
                                }
                                ((C5RE) c0m4.get()).A01(null, "processContent", null);
                                c1zi.Bet("notif_processing", "Process push content");
                                String stringExtra5 = intent.getStringExtra("push_source");
                                if (stringExtra5 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                int intExtra4 = intent.getIntExtra("notif_priority", 0);
                                int intExtra5 = intent.getIntExtra("priority_diff", 0);
                                String stringExtra6 = intent.getStringExtra("extra_notification_sender");
                                String stringExtra7 = intent.getStringExtra("push_content");
                                long length4 = stringExtra7 != null ? stringExtra7.length() : 0;
                                C117565fm c117565fm = (C117565fm) this.A01.A00.get();
                                EnumC110885Ia enumC110885IaValueOf2 = EnumC110885Ia.valueOf(stringExtra5);
                                boolean z7 = true;
                                C24750yX.A0G(enumC110885IaValueOf2, 4);
                                C0M4 c0m47 = c117565fm.A07.A00;
                                ((C110905Ic) c0m47.get()).A07(intExtra, "will_run_push_handlers");
                                C126115wb c126115wbA0B2 = ((C186188pa) c117565fm.A04.A00.get()).A0B(intExtra);
                                c126115wbA0B2.A02("process_content_start");
                                String strA0J11 = abstractC38141kx3.A0d("pnid") ? C0FA.A0J(abstractC38141kx3.A0G("pnid"), null) : null;
                                String strA0q3 = abstractC38141kx3.A0d("mtr_id") ? AbstractC93744aC.A0q(abstractC38141kx3, "mtr_id", null) : null;
                                String strA0q4 = abstractC38141kx3.A0d("message_type_id") ? AbstractC93744aC.A0q(abstractC38141kx3, "message_type_id", null) : null;
                                String strA0q5 = abstractC38141kx3.A0d("nt") ? AbstractC93744aC.A0q(abstractC38141kx3, "nt", null) : null;
                                String strA0J12 = C0FA.A0J(abstractC38141kx3.A0G("type"), null);
                                long jA03 = C0FA.A03(abstractC38141kx3.A0G("time"), 0L);
                                boolean zA0L = C0FA.A0L(abstractC38141kx3.A0G("is_logged_out_push"), false);
                                Integer numValueOf = (!abstractC38141kx3.A0d("unread_count") || (abstractC38141kxA0G = abstractC38141kx3.A0G("unread_count")) == null) ? null : Integer.valueOf(abstractC38141kxA0G.A06());
                                AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kx3.A0G("params");
                                if (abstractC38141kxA0G5 != null) {
                                    strA0J2 = C0FA.A0J(abstractC38141kxA0G5.A0G("PushNotifID"), null);
                                    if (strA0J2 == null) {
                                        strA0J2 = "";
                                    }
                                    strA0J5 = C0FA.A0J(abstractC38141kxA0G5.A0G("n"), null);
                                    strA0J6 = C0FA.A0J(abstractC38141kxA0G5.A0G("a"), null);
                                    strA0J7 = C0FA.A0J(abstractC38141kxA0G5.A0G("d"), null);
                                    strA0J3 = C0FA.A0J(abstractC38141kxA0G5.A0G("topic"), null);
                                    strA0J4 = C0FA.A0J(abstractC38141kxA0G5.A0G("atid"), null);
                                    lValueOf = Long.valueOf(C0FA.A03(abstractC38141kxA0G5.A0G("tid"), 0L));
                                    String strA0J13 = C0FA.A0J(abstractC38141kxA0G5.A0G("tr"), null);
                                    if (strA0J11 == null && (strA0J11 = C0FA.A0J(abstractC38141kxA0G5.A0G("pnid"), null)) != null && strA0J11.length() != 0) {
                                        c126115wbA0B2.A03("pnid", strA0J11);
                                    }
                                    if (strA0q3 == null) {
                                        strA0q3 = C0FA.A0J(abstractC38141kxA0G5.A0G("mtr_id"), null);
                                        if (strA0q3 == null) {
                                            Long l = pushInfraMetaData2.A02;
                                            if (l != null) {
                                                strA0q3 = l.toString();
                                                if (strA0q3 != null) {
                                                    c126115wbA0B2.A03("mtrid", strA0q3);
                                                }
                                            } else {
                                                strA0q3 = null;
                                            }
                                        } else if (strA0q3 != null && strA0q3.length() != 0) {
                                            c126115wbA0B2.A03("mtrid", strA0q3);
                                        }
                                    }
                                    if (strA0q4 == null && (strA0q4 = C0FA.A0J(abstractC38141kxA0G5.A0G("message_type_id"), null)) != null && strA0q4.length() != 0) {
                                        c126115wbA0B2.A03("message_type_id", strA0q4);
                                    }
                                    if (strA0q5 == null && (strA0q5 = C0FA.A0J(abstractC38141kxA0G5.A0G("nt"), null)) != null && strA0q5.length() != 0) {
                                        c126115wbA0B2.A03("unified_notif_type", strA0q5);
                                    }
                                    if (strA0J2.length() > 0) {
                                        c126115wbA0B2.A03("notif_id", strA0J2);
                                    }
                                    c126115wbA0B2.A03("ndid", strA0J7 == null ? "empty_ndid" : strA0J7);
                                    if (strA0J13 != null) {
                                        c126115wbA0B2.A03("is_message_truncated", strA0J13);
                                    }
                                } else {
                                    strA0J2 = "";
                                    strA0J3 = null;
                                    strA0J4 = null;
                                    strA0J5 = null;
                                    strA0J6 = null;
                                    strA0J7 = null;
                                    lValueOf = null;
                                }
                                if (numValueOf != null) {
                                    int iIntValue = numValueOf.intValue();
                                    QuickPerformanceLogger quickPerformanceLoggerA00 = C126115wb.A00(c126115wbA0B2);
                                    int i3 = c126115wbA0B2.A00;
                                    if (quickPerformanceLoggerA00.isMarkerOn(3488631, i3)) {
                                        C126115wb.A00(c126115wbA0B2).markerAnnotate(3488631, i3, "unread_count", iIntValue);
                                        c126115wbA0B2.A02.put("unread_count", String.valueOf(iIntValue));
                                    }
                                }
                                long jNow = ((InterfaceC17960lN) c117565fm.A01.A00.get()).now();
                                Long l2 = pushInfraMetaData2.A04;
                                PushProperty pushProperty = new PushProperty(enumC110885IaValueOf2, Integer.valueOf(intExtra4), Integer.valueOf(intExtra5), lValueOf, strA0J2, strA0J5, strA0J12, strA0J6, l2 != null ? l2.toString() : null, strA0J7, strA0J11, strA0q3, strA0q4, strA0q5, str, intExtra, jNow, jA03, length4, zA0L);
                                AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                                C110905Ic c110905Ic = (C110905Ic) c0m47.get();
                                if (C110905Ic.A06(c110905Ic, pushProperty, "log_push_property_annotations")) {
                                    int i4 = pushProperty.A00;
                                    long jA00 = C110905Ic.A00(c110905Ic, i4);
                                    if (C110905Ic.A01(c110905Ic).isOngoingFlow(jA00)) {
                                        C110905Ic.A03(c110905Ic, pushProperty, jA00);
                                    } else {
                                        C18960nH.A0N("OpenMessagingPushPathLogger", "Flow is inactive while trying to log push property annotations for instance key %d", AnonymousClass001.A1Z(i4));
                                        C110905Ic.A05(c110905Ic, pushProperty, "log_push_property_annotations");
                                    }
                                }
                                if (notificationType.A00(strA0J12)) {
                                    C02M.A05("FbPushDataContentProcessor.processVoipNotification", -1660109073);
                                    try {
                                        if (abstractC38141kx3.A0d("flow_id")) {
                                            C5v7 c5v72 = (C5v7) c117565fm.A0B.A00.get();
                                            long jA0A = c2l64.A0G("flow_id").A0A();
                                            c5v72.A04(jA0A, "voip_notification_received");
                                            if (strA0J3 != null) {
                                                c5v72.A05(jA0A, "topic", strA0J3);
                                            }
                                            C1WD c1wd = (C1WD) c117565fm.A0C.A00.get();
                                            String string2 = pushProperty.A04.toString();
                                            boolean z8 = ((byte[]) c186418pxA00.A00) != null;
                                            C24750yX.A0G(string2, 1);
                                            AbstractC22375Akb.A00(c1wd, "voip_notification_received", new C22816AsA(c1wd, string2, 1, z8));
                                        }
                                        C117565fm.A00(context, c186418pxA00, pushProperty, pushProperty.A04, c117565fm, (ENO) C1C7.A02(null, fbUserSession, 100677), pushInfraMetaData2, pushProperty.A0D, pushProperty.A0C, pushProperty.A0A, atomicBoolean);
                                        C02M.A00(452104365);
                                    } catch (Throwable th) {
                                        C02M.A00(1836840871);
                                        throw th;
                                    }
                                } else if (abstractC38141kx3.A0d("flow_id")) {
                                    C5v7.A00((C5v7) c117565fm.A0B.A00.get()).markerDrop(538655551, (int) (C0FA.A03(abstractC38141kx3.A0G("flow_id"), 0L) & KeyPairVersion.UINT32MAX));
                                }
                                C0M4 c0m48 = c117565fm.A05.A00;
                                boolean zAc7 = ((FbSharedPreferences) c0m48.get()).Ac7(C117565fm.A0H, false);
                                String strA0J14 = abstractC38141kx3.A0d("message") ? C0FA.A0J(abstractC38141kx3.A0G("message"), null) : null;
                                if (zAc7 && strA0J14 != null) {
                                    List listA0x2 = AbstractC93744aC.A0x(strA0J14, ":", 0);
                                    if (listA0x2.isEmpty()) {
                                        listA0t = C17700kr.A00;
                                        strArrA1b = C18N.A1b(listA0t, 0);
                                        if (EnumC110885Ia.A06 != enumC110885IaValueOf2) {
                                        }
                                        if ("orca_message".equals(strA0J12)) {
                                            sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append(strArrA1b[0]);
                                            sbA0k.append(':');
                                            sbA0k.append(c);
                                            sbA0k.append(strArrA1b[1]);
                                            c2l64.A0r("message", new C03L("\"$").A01(new C03L("\"").A02(AnonymousClass001.A0n(sbA0k.toString()).toString(), ""), ""));
                                        } else {
                                            sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append(strArrA1b[0]);
                                            sbA0k.append(':');
                                            sbA0k.append(c);
                                            sbA0k.append(strArrA1b[1]);
                                            c2l64.A0r("message", new C03L("\"$").A01(new C03L("\"").A02(AnonymousClass001.A0n(sbA0k.toString()).toString(), ""), ""));
                                        }
                                    } else {
                                        ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x2);
                                        while (listIteratorA0z2.hasPrevious()) {
                                            if (C18P.A09(listIteratorA0z2) != 0) {
                                                listA0t = C18P.A0t(listA0x2, listIteratorA0z2);
                                                break;
                                            }
                                        }
                                        listA0t = C17700kr.A00;
                                        strArrA1b = C18N.A1b(listA0t, 0);
                                        if (EnumC110885Ia.A06 != enumC110885IaValueOf2) {
                                            c = '\u26a1';
                                        } else {
                                            c = '\u2600';
                                            if (EnumC110885Ia.A0E == enumC110885IaValueOf2) {
                                                c = '\u2744';
                                            }
                                        }
                                        if (("orca_message".equals(strA0J12) || "msg".equals(strA0J12)) && strArrA1b.length == 2) {
                                            sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append(strArrA1b[0]);
                                            sbA0k.append(':');
                                            sbA0k.append(c);
                                            sbA0k.append(strArrA1b[1]);
                                        } else {
                                            sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append(c);
                                            sbA0k.append(strA0J14);
                                        }
                                        c2l64.A0r("message", new C03L("\"$").A01(new C03L("\"").A02(AnonymousClass001.A0n(sbA0k.toString()).toString(), ""), ""));
                                    }
                                }
                                C0M4 c0m49 = c117565fm.A0A.A00;
                                c0m49.get();
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                FbUserSession fbUserSession2 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320163305570341L)) {
                                    String str8 = pushProperty.A08;
                                    String str9 = pushProperty.A0F;
                                    c0m49.get();
                                    String str10 = strA0J12;
                                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                    String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36883113258911140L);
                                    C24750yX.A0C(strBGD);
                                    if (strA0J12 == null) {
                                        str10 = "";
                                    }
                                    String string3 = AbstractC18130li.A0A(strBGD).toString();
                                    Locale locale = Locale.US;
                                    C24750yX.A0D(locale);
                                    String lowerCase = string3.toLowerCase(locale);
                                    C24750yX.A0C(lowerCase);
                                    HashSet hashSet = new HashSet(new C03L("\\s*,\\s*").A04(lowerCase, 0));
                                    String lowerCase2 = str10.toLowerCase(locale);
                                    C24750yX.A0C(lowerCase2);
                                    if (!hashSet.contains("all") && !hashSet.contains(lowerCase2) && (strA0J2.length() != 0 || !C18N.A1X(C1CO.A08(), 36326081770314663L))) {
                                        if (NotificationType.A3g.A00(strA0J12)) {
                                            sbA0n = AnonymousClass001.A0n(strA0J2);
                                            sbA0n.append("_generic");
                                        } else {
                                            if (strA0J12 != null) {
                                                ((C19p) C272118f.A01(66011)).A02();
                                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                C1DO c1do = C1DO.A0A;
                                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                                String strBGU = mobileConfigUnsafeContext.BGU(c1do, 36888413248751391L);
                                                C24750yX.A0C(strBGU);
                                                if (!strBGU.equals("all")) {
                                                    String strBGU2 = mobileConfigUnsafeContext.BGU(c1do, 36888413248751391L);
                                                    C24750yX.A0C(strBGU2);
                                                    List listA0N = AbstractC18130li.A0N(strBGU2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                                    ArrayList arrayList = new ArrayList();
                                                    for (Object obj : listA0N) {
                                                        if (((String) obj).length() != 0) {
                                                            arrayList.add(obj);
                                                        }
                                                    }
                                                    if (!arrayList.isEmpty()) {
                                                        String lowerCase3 = strA0J12.toLowerCase(locale);
                                                        C24750yX.A0C(lowerCase3);
                                                        if (arrayList.contains(lowerCase3)) {
                                                        }
                                                    }
                                                }
                                                sbA0n = AnonymousClass001.A0n(strA0J2);
                                                sbA0n.append(jA03);
                                            }
                                            string = strA0J2;
                                            C0M4 c0m410 = c117565fm.A03.A00;
                                            c126185wj = (C126185wj) c0m410.get();
                                            synchronized (c126185wj) {
                                                zContainsKey = c126185wj.A01.containsKey(string);
                                            }
                                            if (!zContainsKey || enumC110885IaValueOf2 == EnumC110885Ia.A09 || C18N.A0R(c0m48).Ac7(AbstractC29191Ia.A0D, false) || NotificationType.A4B.A00(strA0J12) || NotificationType.A3z.A00(strA0J12) || NotificationType.A1E.A00(strA0J12) || NotificationType.A3e.A00(strA0J12)) {
                                                C126185wj c126185wj2 = (C126185wj) c0m410.get();
                                                synchronized (c126185wj2) {
                                                    if (string != null) {
                                                        HashMap map = c126185wj2.A01;
                                                        if (!map.containsKey(string)) {
                                                            List list = c126185wj2.A02;
                                                            list.add(string);
                                                            C0M4 c0m411 = c126185wj2.A00.A00;
                                                            map.put(string, Long.valueOf(((InterfaceC17960lN) c0m411.get()).now()));
                                                            long jNow2 = ((InterfaceC17960lN) c0m411.get()).now();
                                                            while (!list.isEmpty()) {
                                                                Object obj2 = list.get(0);
                                                                Long l3 = (Long) map.get(obj2);
                                                                if (l3 != null) {
                                                                    if (jNow2 - l3.longValue() <= 1800000) {
                                                                        break;
                                                                    }
                                                                    list.remove(0);
                                                                    map.remove(obj2);
                                                                }
                                                            }
                                                            if (list.size() > 100) {
                                                                while (list.size() > 66) {
                                                                    map.remove(list.remove(0));
                                                                }
                                                            }
                                                            list.size();
                                                        }
                                                    }
                                                }
                                                if (strA0J14 == null) {
                                                }
                                            } else {
                                                C117535fj c117535fj = (C117535fj) C273418w.A0D(c117565fm.A09);
                                                String string4 = enumC110885IaValueOf2.toString();
                                                if (string4 == null) {
                                                    string4 = "";
                                                }
                                                ((C35261ff) C273418w.A0D(c117535fj.A00)).A00(AbstractC10760Rg.A0x("duplicated_push-", string4, "-", strA0J12));
                                                C62112rg c62112rgA0K5 = AbstractC93734aB.A0K(c1od, C117535fj.A00(c117535fj), "notif_debug");
                                                if (c62112rgA0K5.isSampled()) {
                                                    c62112rgA0K5.A7f("message_id", strA0J5);
                                                    AbstractC93744aC.A1B(c62112rgA0K5, "push_id", strA0J2, string4);
                                                    c62112rgA0K5.A7f("type", "ignore_duplicate");
                                                    c62112rgA0K5.A7f("notif_type", strA0J12);
                                                    c62112rgA0K5.Beo();
                                                }
                                                String strName4 = enumC110885IaValueOf2.name();
                                                if (strName4 != null && (strName4.equals("MOEN_PUSH_SYNC") || strName4.equals("MOEN_LOCAL_PUSH_SYNC"))) {
                                                    AbstractC272018e.A05(147975);
                                                    if (strA0J11 == null) {
                                                        strA0J11 = StrictModeDI.empty;
                                                    }
                                                    C62112rg c62112rgA0K6 = AbstractC93734aB.A0K(c1od, AbstractC93754aD.A0K(), "moen_client_payload_dropped");
                                                    if (c62112rgA0K6.isSampled()) {
                                                        c62112rgA0K6.A7f("pnid", strA0J11);
                                                        c62112rgA0K6.A7f("reason", "drop_by_ndid_dedup");
                                                        c62112rgA0K6.Beo();
                                                    }
                                                }
                                                c126115wbA0B2.A03("dedup_source", "MEMORY");
                                                c126115wbA0B2.A04("dup_notifs", str8, str9, strName4, (short) 216);
                                                C110905Ic c110905Ic2 = (C110905Ic) c0m47.get();
                                                if (C110905Ic.A06(c110905Ic2, pushProperty, "cancelled")) {
                                                    long jA002 = C110905Ic.A00(c110905Ic2, pushProperty.A00);
                                                    if (C110905Ic.A01(c110905Ic2).isOngoingFlow(jA002)) {
                                                        C110905Ic.A03(c110905Ic2, pushProperty, jA002);
                                                        C110905Ic.A01(c110905Ic2).flowEndCancel(jA002, "duplicate_push_notif_id", null);
                                                    } else {
                                                        C110905Ic.A05(c110905Ic2, pushProperty, "notification_cancelled");
                                                    }
                                                }
                                            }
                                        }
                                        string = sbA0n.toString();
                                        C0M4 c0m4102 = c117565fm.A03.A00;
                                        c126185wj = (C126185wj) c0m4102.get();
                                        synchronized (c126185wj) {
                                        }
                                    } else if (strA0J14 == null) {
                                        boolean z9 = strA0J14.length() == 0;
                                        c126115wbA0B2.A05("is_message_empty", z9);
                                        for (C117555fl c117555fl : c117565fm.A0E) {
                                            C5JV c5jv = c117555fl.A01;
                                            FbUserSession fbUserSession3 = c117555fl.A00;
                                            C62112rg c62112rgA003 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), c1od, "messenger_business_notif_push_handler_impression");
                                            if (C5JV.A04(c5jv)) {
                                                String str11 = pushProperty.A0D;
                                                if (C5JV.A05(c5jv, str11 != null ? str11 : "") && c62112rgA003.isSampled()) {
                                                    c62112rgA003.A7f("event_location", "business_inbox_notification");
                                                    C7DF c7df = new C7DF();
                                                    c7df.A07("notification_push_handler", "");
                                                    String str12 = pushProperty.A0A;
                                                    if (str12 == null) {
                                                        str12 = "";
                                                    }
                                                    c7df.A07("notification_message_id", str12);
                                                    if (str11 == null) {
                                                        str11 = "";
                                                    }
                                                    c7df.A07("notification_type", str11);
                                                    String str13 = pushProperty.A08;
                                                    if (str13 == null) {
                                                        str13 = "";
                                                    }
                                                    c7df.A07("notification_delivery_id", str13);
                                                    c7df.A07("notification_state", "success");
                                                    c62112rgA003.A7h(c7df, "event_data");
                                                    c62112rgA003.A6X("page_id", C5JV.A00(fbUserSession3));
                                                    c62112rgA003.Beo();
                                                }
                                            }
                                        }
                                        C31451Su c31451Su = (C31451Su) c117565fm.A06.A00.get();
                                        NotificationType notificationType2 = NotificationType.A6C;
                                        String str14 = pushProperty.A0D;
                                        if (notificationType2.A00(str14)) {
                                            c31451Su.A01 = ((C0Js) c31451Su.A02.A00.get()).now();
                                        } else if (NotificationType.A5e.A00(str14)) {
                                            c31451Su.A00 = C273418w.A01(c31451Su.A02);
                                        }
                                        List list2 = c31451Su.A03;
                                        synchronized (list2) {
                                            Iterator it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                ((InterfaceC90154In) it3.next()).CHt(pushProperty, strA0J4);
                                            }
                                        }
                                        C0M4 c0m412 = c117565fm.A09.A00;
                                        C117535fj c117535fj2 = (C117535fj) c0m412.get();
                                        EnumC110885Ia enumC110885Ia = pushProperty.A04;
                                        String str15 = pushProperty.A0A;
                                        C35261ff c35261ff = (C35261ff) c117535fj2.A00.A00.get();
                                        StringBuilder sb = new StringBuilder("notif_arrived-");
                                        sb.append(enumC110885Ia);
                                        sb.append("-");
                                        sb.append(str14);
                                        c35261ff.A00(sb.toString());
                                        C62112rg c62112rgA004 = C1NF.A00((C1NF) C117535fj.A00(c117535fj2), c1od, "notif_arrived");
                                        if (c62112rgA004.isSampled()) {
                                            c62112rgA004.A7f(Property.SYMBOL_Z_ORDER_SOURCE, enumC110885Ia.toString());
                                            c62112rgA004.A7f("sender_id", pushProperty.A0H);
                                            c62112rgA004.A7f("notif_type", str14);
                                            c62112rgA004.A7f("push_id", pushProperty.A0C);
                                            c62112rgA004.A7f("message_id", str15);
                                            c62112rgA004.A7f("delivery_id", pushProperty.A08);
                                            c62112rgA004.A69("notif_time", Integer.valueOf((int) pushProperty.A03));
                                            c62112rgA004.A5N("logged_out_push", Boolean.valueOf(pushProperty.A0J));
                                            c62112rgA004.Beo();
                                        }
                                        if (notificationType.A00(strA0J12)) {
                                            ((C117535fj) c0m412.get()).A01(pushProperty, "voip_arrived");
                                        }
                                        if (NotificationType.A6n.A00(strA0J12) || NotificationType.A5e.A00(strA0J12) || NotificationType.A4p.A00(strA0J12)) {
                                            String string5 = enumC110885IaValueOf2.toString();
                                            if (EnumC110885Ia.A06 == enumC110885IaValueOf2) {
                                                string5 = AbstractC10760Rg.A0c(string5, stringExtra6, '(', ')');
                                            }
                                            c117565fm.A0D.Bes(AbstractC10760Rg.A16("===[notif_arrived] source = ", string5, "; type = ", strA0J12, "; notifId = ", strA0J2, "; msgId = ", strA0J5));
                                        }
                                        c126115wbA0B2.A02("process_push_handlers_start");
                                        c126115wbA0B2.A05("is_background", ((C1GO) c117565fm.A00.A00.get()).A0I());
                                        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                                        C186418px c186418px2 = c186418pxA00;
                                        PushInfraMetaData pushInfraMetaData3 = pushInfraMetaData2;
                                        String str16 = strA0J2;
                                        String str17 = strA0J5;
                                        C117565fm.A01(context, c186418px2, pushProperty, enumC110885IaValueOf2, c117565fm, pushInfraMetaData3, strA0J12, str16, str17, c117565fm.A0F, atomicBoolean, atomicBoolean2);
                                        C117565fm.A01(context, c186418px2, pushProperty, enumC110885IaValueOf2, c117565fm, pushInfraMetaData3, strA0J12, str16, str17, C273318u.A08(context, 83), atomicBoolean, atomicBoolean2);
                                        C117565fm.A01(context, c186418pxA00, pushProperty, enumC110885IaValueOf2, c117565fm, pushInfraMetaData2, strA0J12, strA0J2, strA0J5, AbstractC29061Hl.A07(fbUserSession, 82), atomicBoolean, atomicBoolean2);
                                        z7 = atomicBoolean.get();
                                        c126115wbA0B2.A05("is_push_handled_wo_exception", z7);
                                        if (!atomicBoolean2.get()) {
                                            c126115wbA0B2.A04("no_render_handler", pushProperty.A08, pushProperty.A0F, enumC110885Ia.name(), (short) 3);
                                        }
                                    }
                                }
                                C110905Ic c110905Ic3 = (C110905Ic) c0m42.get();
                                if (z7) {
                                    c110905Ic3.A07(intExtra, "push_handler_processed_notif");
                                } else {
                                    c110905Ic3.A0B("push_handler_failed", intExtra);
                                }
                                AbstractC58892l4.A02();
                                return;
                            }
                        }
                    } else {
                        z = false;
                        if (abstractC38141kxA0F.A0d("eb")) {
                        }
                        c126135wd = (C126135wd) this.A02.A00.get();
                        synchronized (c126135wd) {
                        }
                    }
                }
            }
            AbstractC58892l4.A01();
            ((C110905Ic) c0m42.get()).A0B("payload_decryption_failed", intExtra);
            c1zi.Bet("notif_processing", "Null push intent content");
            C1WI.A00().A00("Null push intent content");
        }
        enumC110885IaValueOf = null;
        String stringExtra32 = intent.getStringExtra("extra_notification_id");
        if (stringExtra != null) {
            jSONObject = new JSONObject(stringExtra);
            if (jSONObject.has("title")) {
            }
            if (jSONObject.has("message")) {
            }
            jSONObject.toString();
        }
        c117545fk = this.A08;
        if (c117545fk.A02) {
        }
        c126115wbA0B.A03("push_source", strName2);
        if (stringExtra == null) {
        }
        AbstractC58892l4.A01();
        ((C110905Ic) c0m42.get()).A0B("payload_decryption_failed", intExtra);
        c1zi.Bet("notif_processing", "Null push intent content");
        C1WI.A00().A00("Null push intent content");
    }
}
