package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CurrentFacts extends C0JW {

    @SerializedName("current_stars")
    public final String currentStars;

    @SerializedName("game_state")
    public final String gameState;

    @SerializedName("is_action_valid")
    public final String isActionValid;

    @SerializedName("is_user_action_creative")
    public final String isUserActionCreative;

    @SerializedName("outcome")
    public final String outcome;

    @SerializedName("recommended_next_response")
    public final String recommendedNextResponse;

    @SerializedName("score")
    public final String score;

    @SerializedName("sergeant_levers")
    public final String sergeantLevers;

    @SerializedName("sergeant_trauma")
    public final String sergeantTrauma;

    public CurrentFacts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.isActionValid = str;
        this.isUserActionCreative = str2;
        this.sergeantLevers = str3;
        this.sergeantTrauma = str4;
        this.score = str5;
        this.currentStars = str6;
        this.gameState = str7;
        this.outcome = str8;
        this.recommendedNextResponse = str9;
    }

    public static /* synthetic */ CurrentFacts copy$default(CurrentFacts currentFacts, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        String str10 = str9;
        String str11 = str8;
        String str12 = str7;
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str;
        if ((i & 1) != 0) {
            str18 = currentFacts.isActionValid;
        }
        if ((i & 2) != 0) {
            str17 = currentFacts.isUserActionCreative;
        }
        if ((i & 4) != 0) {
            str16 = currentFacts.sergeantLevers;
        }
        if ((i & 8) != 0) {
            str15 = currentFacts.sergeantTrauma;
        }
        if ((i & 16) != 0) {
            str14 = currentFacts.score;
        }
        if ((i & 32) != 0) {
            str13 = currentFacts.currentStars;
        }
        if ((i & 64) != 0) {
            str12 = currentFacts.gameState;
        }
        if ((i & 128) != 0) {
            str11 = currentFacts.outcome;
        }
        if ((i & 256) != 0) {
            str10 = currentFacts.recommendedNextResponse;
        }
        return new CurrentFacts(str18, str17, str16, str15, str14, str13, str12, str11, str10);
    }

    public final String component1() {
        return this.isActionValid;
    }

    public final String component2() {
        return this.isUserActionCreative;
    }

    public final String component3() {
        return this.sergeantLevers;
    }

    public final String component4() {
        return this.sergeantTrauma;
    }

    public final String component5() {
        return this.score;
    }

    public final String component6() {
        return this.currentStars;
    }

    public final String component7() {
        return this.gameState;
    }

    public final String component8() {
        return this.outcome;
    }

    public final String component9() {
        return this.recommendedNextResponse;
    }

    public final CurrentFacts copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new CurrentFacts(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CurrentFacts) {
                CurrentFacts currentFacts = (CurrentFacts) obj;
                if (!C24750yX.areEqual(this.isActionValid, currentFacts.isActionValid) || !C24750yX.areEqual(this.isUserActionCreative, currentFacts.isUserActionCreative) || !C24750yX.areEqual(this.sergeantLevers, currentFacts.sergeantLevers) || !C24750yX.areEqual(this.sergeantTrauma, currentFacts.sergeantTrauma) || !C24750yX.areEqual(this.score, currentFacts.score) || !C24750yX.areEqual(this.currentStars, currentFacts.currentStars) || !C24750yX.areEqual(this.gameState, currentFacts.gameState) || !C24750yX.areEqual(this.outcome, currentFacts.outcome) || !C24750yX.areEqual(this.recommendedNextResponse, currentFacts.recommendedNextResponse)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getCurrentStars() {
        return this.currentStars;
    }

    public final String getGameState() {
        return this.gameState;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getRecommendedNextResponse() {
        return this.recommendedNextResponse;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getSergeantLevers() {
        return this.sergeantLevers;
    }

    public final String getSergeantTrauma() {
        return this.sergeantTrauma;
    }

    public int hashCode() {
        return (((((((((((((((C18P.A05(this.isActionValid) * 31) + C18P.A05(this.isUserActionCreative)) * 31) + C18P.A05(this.sergeantLevers)) * 31) + C18P.A05(this.sergeantTrauma)) * 31) + C18P.A05(this.score)) * 31) + C18P.A05(this.currentStars)) * 31) + C18P.A05(this.gameState)) * 31) + C18P.A05(this.outcome)) * 31) + AbstractC93734aB.A04(this.recommendedNextResponse);
    }

    public final String isActionValid() {
        return this.isActionValid;
    }

    public final String isUserActionCreative() {
        return this.isUserActionCreative;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CurrentFacts(isActionValid=");
        sbA0k.append(this.isActionValid);
        sbA0k.append(", isUserActionCreative=");
        sbA0k.append(this.isUserActionCreative);
        sbA0k.append(", sergeantLevers=");
        sbA0k.append(this.sergeantLevers);
        sbA0k.append(", sergeantTrauma=");
        sbA0k.append(this.sergeantTrauma);
        sbA0k.append(", score=");
        sbA0k.append(this.score);
        sbA0k.append(", currentStars=");
        sbA0k.append(this.currentStars);
        sbA0k.append(", gameState=");
        sbA0k.append(this.gameState);
        sbA0k.append(", outcome=");
        sbA0k.append(this.outcome);
        sbA0k.append(", recommendedNextResponse=");
        return AbstractC22360AkL.A0t(this.recommendedNextResponse, sbA0k);
    }

    public /* synthetic */ CurrentFacts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) == 0 ? str9 : null);
    }

    public CurrentFacts() {
        this(null, null, null, null, null, null, null, null, null);
    }
}
