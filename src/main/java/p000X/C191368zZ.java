package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.views.RtcUnsupportedRingTypeDialogFragment;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.nio.charset.Charset;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191368zZ extends C4I1 {

    /* renamed from: $t */
    public final int f601$t;
    public final Object A00;

    public C191368zZ(Object obj, int i) {
        this.f601$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4I1
    public void A01() {
        switch (this.f601$t) {
            case 1:
                C8GI c8gi = (C8GI) this.A00;
                C8KW.A00(C8GI.A06(c8gi), c8gi);
                break;
            case 2:
                C176178Kg.A01((C176178Kg) this.A00);
                break;
        }
    }

    @Override // p000X.C4I1
    public void A04() {
        switch (this.f601$t) {
            case 3:
                C8J7 c8j7 = (C8J7) this.A00;
                c8j7.A0A = false;
                c8j7.A08 = false;
                break;
            case 7:
                C8JU c8ju = (C8JU) this.A00;
                c8ju.A0A.clear();
                c8ju.A0B.clear();
                c8ju.A0E.clear();
                c8ju.A0D.clear();
                c8ju.A00 = null;
                c8ju.A01 = C0RG.A0C;
                c8ju.A0C.clear();
                C8I6 c8i6 = (C8I6) C273418w.A0D(c8ju.A08);
                InterfaceC23460v8 interfaceC23460v8 = c8i6.A03;
                C0K8[] c0k8Arr = C8I6.A05;
                interfaceC23460v8.D61(false, c0k8Arr[0]);
                c8i6.A04.D61(false, c0k8Arr[1]);
                c8i6.A02.D61(false, c0k8Arr[2]);
                break;
        }
    }

    @Override // p000X.C4I1
    public void A07() {
        if (6 - this.f601$t == 0) {
            C8K4.A01((C8K4) this.A00);
        }
    }

    @Override // p000X.C4I1
    public void A08() {
        if (8 - this.f601$t == 0) {
            ((C176238Kr) this.A00).A0b();
        }
    }

    @Override // p000X.C4I1
    public void A0A(C8MC c8mc) {
        if (4 - this.f601$t == 0) {
            C8r3 c8r3 = (C8r3) this.A00;
            if (C8r3.A0S(c8r3)) {
                Fragment fragment = (Fragment) C8r3.A0N(c8r3);
                String str = c8mc.A09;
                if (str == null) {
                    str = "";
                }
                C24750yX.A0C(str);
                RtcUnsupportedRingTypeDialogFragment rtcUnsupportedRingTypeDialogFragment = new RtcUnsupportedRingTypeDialogFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("name", str);
                rtcUnsupportedRingTypeDialogFragment.setArguments(bundleA0G);
                rtcUnsupportedRingTypeDialogFragment.A1G(new C0A7(fragment.getChildFragmentManager()), "dialog", true);
            }
        }
    }

    @Override // p000X.C4I1
    public void A0B(String str, byte[] bArr) throws JSONException {
        switch (this.f601$t) {
            case 0:
                C175478Hb c175478Hb = (C175478Hb) this.A00;
                C273418w.A0G(c175478Hb.A0C);
                FbUserSession fbUserSession = c175478Hb.A05;
                if (C209689yP.A00(fbUserSession, str)) {
                    if (!str.equals("available_interactive_effects")) {
                        if (!str.equals("available_interactive_effects_request") || AbstractC165627oS.A0O(c175478Hb.A0B).A05().size() <= 0) {
                            return;
                        }
                        ((C201069gJ) C273418w.A0D(c175478Hb.A0F)).A00(fbUserSession, ((C175558Hj) C273418w.A0D(c175478Hb.A0E)).A01(), null);
                        return;
                    }
                    C201069gJ c201069gJ = (C201069gJ) C273418w.A0D(c175478Hb.A0F);
                    Charset charsetForName = Charset.forName("UTF-8");
                    C24750yX.A0C(charsetForName);
                    String str2 = new String(bArr, charsetForName);
                    C1F6 c1f6 = new C1F6();
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(str2);
                        String string = jSONObjectA18.getString("user_id");
                        if (string != null) {
                            JSONArray jSONArray = jSONObjectA18.getJSONArray("effects");
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                c1f6.A08(jSONArray.getString(i));
                            }
                            ImmutableSet immutableSetBuild = c1f6.build();
                            C24750yX.A0C(immutableSetBuild);
                            C0SN c0sn = new C0SN(0);
                            C06A c06a = c175478Hb.A04;
                            synchronized (c06a) {
                                for (ImmutableSet immutableSet : c06a.values()) {
                                    C24750yX.A0F(immutableSet);
                                    c0sn.addAll(immutableSet);
                                }
                                c06a.put(string, immutableSetBuild);
                            }
                            ImmutableList immutableListM410of = c175478Hb.A01;
                            if (immutableListM410of == null) {
                                C175478Hb.A00(c175478Hb, immutableListM410of);
                                immutableListM410of = ImmutableList.m410of();
                            }
                            C175478Hb.A00(c175478Hb, immutableListM410of);
                            return;
                        }
                        return;
                    } catch (JSONException unused) {
                        ((C35261ff) C273418w.A0D(c201069gJ.A01)).A01("rtc_android_effects_available_json_parse_error");
                        return;
                    }
                }
                return;
            case 5:
                if ("codec_avatar_streaming_start".equals(str)) {
                    C8GH c8gh = (C8GH) this.A00;
                    if (c8gh.A02) {
                        return;
                    }
                    c8gh.A02 = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    @Override // p000X.C4I1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0C(String str, int i) {
        boolean z;
        boolean z2;
        int i2;
        CallModel callModelA00;
        ArrayList arrayList;
        switch (this.f601$t) {
            case 4:
                C8GH c8gh = (C8GH) this.A00;
                C0M4 c0m4 = c8gh.A0M.A00;
                C8GN c8gn = (C8GN) c0m4.get();
                C80113nm c80113nm = ((AbstractC191338zW) c8gh).A00;
                C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm);
                C24750yX.A0G(c80023ndA0u, 1);
                CallModel callModelA002 = C8GN.A00(c8gn, c80023ndA0u);
                if ((callModelA002 == null || (arrayList = callModelA002.remoteParticipants) == null || arrayList.size() != 1) && !(i == 10 && C18N.A1X(C1CO.A03(), 72342131326656797L))) {
                    z = false;
                } else if (!((C125315v5) C273418w.A0D(c8gn.A01)).A01(c8gn.A00, ((C40531pn) C8GN.A01(c8gn)).A05)) {
                    boolean zA04 = c8gn.A04(c80023ndA0u);
                    z = true;
                    if (!zA04) {
                    }
                }
                boolean zA05 = ((C8GN) c0m4.get()).A05(AbstractC165607oQ.A0u(c80113nm));
                C8GN c8gn2 = (C8GN) c0m4.get();
                C80023nd c80023ndA0u2 = AbstractC165607oQ.A0u(c80113nm);
                C24750yX.A0G(c80023ndA0u2, 0);
                boolean z3 = false;
                if (((C125315v5) C273418w.A0D(c8gn2.A01)).A02(c8gn2.A00, ((C40531pn) C8GN.A01(c8gn2)).A05) && (callModelA00 = C8GN.A00(c8gn2, c80023ndA0u2)) != null && callModelA00.selfParticipant.isCaller) {
                    z3 = true;
                }
                if (c8gh.A04 && z3) {
                    z2 = true;
                    if (zA05) {
                    }
                } else {
                    z2 = false;
                }
                c8gh.A04 = z2;
                if (C8r3.A0S(c8gh)) {
                    C206309qW c206309qW = (C206309qW) C273418w.A0D(c8gh.A08);
                    C49W c49wA02 = C8GH.A02(c8gh);
                    Context contextRequireContext = ((Fragment) C8r3.A0N(c8gh)).requireContext();
                    C24750yX.A0G(c49wA02, 1);
                    ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A07(contextRequireContext, 66264);
                    if (viewerContext != null && viewerContext.mIsRoomGuestContext) {
                        ((C30781Pp) C273418w.A0D(c206309qW.A00)).A01(contextRequireContext);
                    }
                }
                if (c8gh.A04) {
                    i2 = 11;
                } else if (zA05) {
                    i2 = 10;
                } else if (z) {
                    i2 = 6;
                } else {
                    i2 = 5;
                    if (str.equals("multi_call_answered")) {
                        i2 = 4;
                    }
                }
                C175818Im c175818ImA01 = C8GH.A01(c8gh);
                c175818ImA01.A02 = i2;
                c175818ImA01.A0I = false;
                if (i2 != 5) {
                    C175828In.A00(c175818ImA01, c8gh);
                    return false;
                }
                c175818ImA01.A04 = c8gh.A00;
                String str2 = c8gh.A01;
                c175818ImA01.A09 = str2;
                C2N6.A07(str2, "selfProfileURL");
                c175818ImA01.A0G = c8gh.A03;
                C175828In.A00(c175818ImA01, c8gh);
                return true;
            case 5:
            case 6:
            case 7:
            default:
                return false;
            case 8:
                ((C176238Kr) this.A00).A0b();
                return false;
        }
    }
}
