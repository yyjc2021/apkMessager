package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5qI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5qI extends C0JW {
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public final long A06;
    public final EnumC122785qF A07;
    public final Integer A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;

    public C5qI(EnumC122785qF enumC122785qF, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j, long j2, long j3) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str4, 5);
        C24750yX.A0G(str5, 6);
        this.A0A = str;
        this.A0B = str2;
        this.A04 = str3;
        this.A07 = enumC122785qF;
        this.A05 = str4;
        this.A03 = str5;
        this.A0C = str6;
        this.A0D = str7;
        this.A08 = num;
        this.A06 = j;
        this.A01 = j2;
        this.A00 = j3;
        this.A0E = str8;
        this.A09 = str9;
        this.A02 = str10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00() {
        String str;
        String str2;
        String str3;
        String str4 = this.A04;
        switch (str4.hashCode()) {
            case -1874205394:
                if (str4.equals("msgr_e2ee_message_reminder")) {
                    str = "thread_id";
                    return A01(str);
                }
                return this.A09;
            case -1432283924:
                str2 = "messenger_new_friend_bump";
                if (str4.equals(str2)) {
                    str = "target_user_id";
                    return A01(str);
                }
                return this.A09;
            case -1266283874:
                str2 = "friend";
                if (str4.equals(str2)) {
                }
                return this.A09;
            case -96849274:
                str3 = "messenger_community_digest";
                if (str4.equals(str3)) {
                    str = "community_id";
                    return A01(str);
                }
                return this.A09;
            case 290988253:
                str3 = "messenger_community_channel_creation";
                if (str4.equals(str3)) {
                }
                return this.A09;
            case 511499482:
                str3 = "messenger_community_chat_join_request_added_batched";
                if (str4.equals(str3)) {
                }
                return this.A09;
            case 839469436:
                str3 = "public_channels_new_channel_notif";
                if (str4.equals(str3)) {
                }
                return this.A09;
            case 893833541:
                str3 = "messenger_community_admin_direct_invite_generic";
                if (str4.equals(str3)) {
                }
                return this.A09;
            case 913625596:
                str3 = "messenger_community_member_request_admin";
                if (str4.equals(str3)) {
                }
                return this.A09;
            case 1272798692:
                str3 = "messenger_community_chat_join_request_added_single_requester";
                if (str4.equals(str3)) {
                }
                return this.A09;
            default:
                return this.A09;
        }
    }

    public final String A01(String str) throws JSONException {
        String str2 = this.A02;
        String string = null;
        if (str2 == null) {
            return null;
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(str2);
            if (jSONObjectA18.has(str)) {
                string = jSONObjectA18.getString(str);
                return string;
            }
        } catch (JSONException unused) {
        }
        return string;
    }

    public final boolean A02() {
        return this.A00 == 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5qI) {
                C5qI c5qI = (C5qI) obj;
                if (!C24750yX.areEqual(this.A0A, c5qI.A0A) || !C24750yX.areEqual(this.A0B, c5qI.A0B) || !C24750yX.areEqual(this.A04, c5qI.A04) || this.A07 != c5qI.A07 || !C24750yX.areEqual(this.A05, c5qI.A05) || !C24750yX.areEqual(this.A03, c5qI.A03) || !C24750yX.areEqual(this.A0C, c5qI.A0C) || !C24750yX.areEqual(this.A0D, c5qI.A0D) || this.A08 != c5qI.A08 || this.A06 != c5qI.A06 || this.A01 != c5qI.A01 || this.A00 != c5qI.A00 || !C24750yX.areEqual(this.A0E, c5qI.A0E) || !C24750yX.areEqual(this.A09, c5qI.A09) || !C24750yX.areEqual(this.A02, c5qI.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A0C, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A07, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A0B, AbstractC93734aB.A03(this.A0A))))))) + C18P.A05(this.A0D)) * 31;
        int iIntValue = this.A08.intValue();
        return (((((AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A06, AbstractC93754aD.A05(1 != iIntValue ? "CIRCLE" : "ROUND_RECT", iIntValue, iA04)))) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A02)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JewelObject(id=");
        sbA0k.append(this.A0A);
        sbA0k.append(", notifSubtype=");
        sbA0k.append(this.A04);
        sbA0k.append(", title=");
        sbA0k.append(this.A05);
        sbA0k.append(", body=");
        sbA0k.append(this.A03);
        sbA0k.append(", seenTimestampMS=");
        sbA0k.append(this.A01);
        sbA0k.append(", readTimestampMS=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC22351AkC.A00(213));
        sbA0k.append(this.A0C);
        sbA0k.append(", secondaryProfilePicUrl=");
        sbA0k.append(this.A0D);
        sbA0k.append(", profilePicRenderStyle=");
        Integer num = this.A08;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "CIRCLE" : "ROUND_RECT" : StrictModeDI.empty);
        sbA0k.append(ECE.A00(95));
        sbA0k.append(this.A0E);
        sbA0k.append(", actorId=");
        sbA0k.append(this.A09);
        sbA0k.append(", actionParams=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
