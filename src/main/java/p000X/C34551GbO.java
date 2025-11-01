package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardUserInfo;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GbO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34551GbO implements InterfaceC11980Wo {

    /* renamed from: $t */
    public final int f1815$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C34551GbO(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1815$t = i;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC11980Wo
    public final void C6n(String str, Bundle bundle) throws IllegalAccessException, JSONException, IllegalArgumentException {
        Parcelable.Creator creator;
        String string;
        InterfaceC76673fl interfaceC76673fl;
        C8BY c8by;
        String str2;
        List listA07;
        Integer num;
        if (this.f1815$t != 0) {
            C24750yX.A0G(bundle, 1);
            Serializable serializable = bundle.getSerializable("action");
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardAction");
            CJX cjx = (CJX) serializable;
            C32931FfM c32931FfM = (C32931FfM) this.A03;
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            User user = ((ProfileCardUserInfo) this.A02).A02;
            C09Z c09z = (C09Z) this.A01;
            if (!c09z.isAdded()) {
                C78343kV.A03.A08("ProfileCardLauncher", AnonymousClass001.A0Z(cjx, "Fragment is not attached. Ignoring action: ", AnonymousClass001.A0k()), C18N.A1Z());
                return;
            }
            int iOrdinal = cjx.ordinal();
            if (iOrdinal == 0) {
                interfaceC76673fl = c32931FfM.A00.A00.A00;
                c8by = (C8BY) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66419);
                str2 = user.A17;
                listA07 = C24750yX.A07(str2);
                num = C0RG.A00;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                ((C34410GQa) AbstractC93744aC.A0c((Context) AbstractC93744aC.A0f(c32931FfM.A00, 66026), 1, 100121)).A03(c09z.getParentFragmentManager(), fbUserSession, user);
                return;
            } else {
                interfaceC76673fl = c32931FfM.A00.A00.A00;
                c8by = (C8BY) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66419);
                str2 = user.A17;
                listA07 = C24750yX.A07(str2);
                num = C0RG.A01;
            }
            c8by.A0k(num, "profile_detail_view", listA07);
            c09z.A0z();
            C8JM c8jm = (C8JM) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 68187);
            C24750yX.A0C(str2);
            C56332fO c56332fOA00 = C8JM.A00(c8jm, "tapped_detailed_join_request_profile");
            String strA02 = C8JM.A02(c8jm);
            if (c56332fOA00 != null) {
                c56332fOA00.A0C("links_link_url", strA02);
                c56332fOA00.A0D("targeted_user_ids", ImmutableList.m411of((Object) str2));
                c56332fOA00.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(321), "tapped_detailed_join_request_profile", strA02, str2);
            return;
        }
        C24750yX.A0G(bundle, 1);
        if (bundle.getBoolean(AbstractC22351AkC.A00(720), false)) {
            C146686sy.A00((Fragment) this.A00);
            return;
        }
        Object obj = MusicData.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            throw AbstractC22361AkM.A0i(MusicData.class);
        }
        MusicData musicData = (MusicData) ((Parcelable) AbstractC08260Ek.A01(creator, bundle.getParcelable(AbstractC22351AkC.A00(189)), MusicData.class));
        if (musicData != null) {
            long j = bundle.getLong(AbstractC22351AkC.A00(190));
            String strValueOf = String.valueOf(musicData.A01);
            String str3 = musicData.A0C;
            String str4 = musicData.A0B;
            String str5 = musicData.A06;
            boolean z = musicData.A0E;
            String str6 = musicData.A08;
            if (str6 == null) {
                str6 = musicData.A09;
            }
            ThreadKey threadKey = (ThreadKey) this.A02;
            C24750yX.A0J(str3, str4);
            C24750yX.A0G(str6, 6);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C27063CoE) C271918d.A00(83285).get()).A00), AbstractC165597oP.A00(24));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", "");
                c62112rgA0A.A5q(CO5.A0M, "send_source");
                c62112rgA0A.A7f("item_id", "");
                c62112rgA0A.A5q(EnumC198459Zb.MUSIC, AbstractC93724aA.A00(205));
                c62112rgA0A.A5q(AbstractC77253iK.A00(threadKey), "thread_type");
                c62112rgA0A.Beo();
            }
            FXM fxm = (FXM) AbstractC165617oR.A0o(this.A01);
            C34017G0i c34017G0i = (C34017G0i) C273418w.A0D(fxm.A02);
            FbUserSession fbUserSession2 = fxm.A00;
            C24750yX.A0G(fbUserSession2, 0);
            SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", null, null, null, null, str6, str3, str4, null, null, null, null, null, null, null, null, null, 0, 3046, false);
            C5QF c5qfA0k = ECF.A0k(((A6P) C273418w.A0D(c34017G0i.A00)).A0J(fbUserSession2, threadKey, ""));
            c5qfA0k.A0S = GF5.A00(null, null, sendTamXMAMessageParams);
            Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
            C273418w.A0G(fxm.A02);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            String strA00 = AbstractC44809L6o.A00(157);
            try {
                if (strValueOf == null) {
                    AbstractC93734aB.A1Z(strA00, jSONObjectA15);
                } else {
                    jSONObjectA15.put(strA00, strValueOf);
                }
            } catch (JSONException unused) {
            }
            try {
                jSONObjectA15.put(AbstractC93724aA.A00(1605), str4);
            } catch (JSONException unused2) {
            }
            try {
                jSONObjectA15.put("song_title", str3);
            } catch (JSONException unused3) {
            }
            Long lValueOf = Long.valueOf(j);
            String strA002 = AnonymousClass000.A00(264);
            try {
                if (lValueOf == null || (string = lValueOf.toString()) == null) {
                    AbstractC93734aB.A1Z(strA002, jSONObjectA15);
                } else {
                    jSONObjectA15.put(strA002, string);
                }
            } catch (JSONException unused4) {
            }
            try {
                if (Boolean.valueOf(z) == null) {
                    AbstractC93734aB.A1Z("is_explicit", jSONObjectA15);
                } else {
                    jSONObjectA15.put("is_explicit", z);
                }
            } catch (JSONException unused5) {
            }
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            try {
                jSONObjectA152.put("cta_type", EnumC188568uh.XMA_MUSIC_ARTIST.toString());
            } catch (JSONException unused6) {
            }
            try {
                if (str5 == null) {
                    AbstractC93734aB.A1Z("action_url", jSONObjectA152);
                } else {
                    jSONObjectA152.put("action_url", str5);
                }
            } catch (JSONException unused7) {
            }
            try {
                jSONObjectA15.put("cta_artist", jSONObjectA152);
            } catch (JSONException unused8) {
            }
            EZX ezx = new EZX();
            ezx.A03(EnumC138776ej.SINGLE, "layout_type");
            ezx.A05(TraceFieldType.ContentType, 3046);
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("__typename", "XMSGXmaMusicTemplateData");
            } catch (JSONException unused9) {
            }
            try {
                jSONObjectA153.put("custom_template_data", jSONObjectA15);
            } catch (JSONException unused10) {
            }
            try {
                jSONObjectA153.put("__typename", "XMSGXmaSingleContent");
            } catch (JSONException unused11) {
            }
            try {
                AbstractC93734aB.A1O(ezx, jSONObjectA153, "content");
            } catch (JSONException unused12) {
            }
            ((C5QQ) C273418w.A0D(fxm.A01)).A0N(C5QV.A0z, new C5XE(ezx.A00), messageA0g, null, NavigationTrigger.A03("music_sticker_tag"), "music_sticker_tag", null, false);
        }
    }
}
