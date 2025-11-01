package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class FeedRankingViewModel extends C0JW {

    @SerializedName("ranking_prompt")
    public final String rankingPrompt;

    @SerializedName("search_keywords")
    public final String searchKeywords;

    @SerializedName("should_trigger_feed_refresh")
    public final boolean shouldTriggerFeedRefresh;

    @SerializedName("should_trigger_search")
    public final boolean shouldTriggerSearch;

    public FeedRankingViewModel(boolean z, String str, String str2, boolean z2) {
        C24750yX.A0J(str, str2);
        this.shouldTriggerFeedRefresh = z;
        this.rankingPrompt = str;
        this.searchKeywords = str2;
        this.shouldTriggerSearch = z2;
    }

    public static /* synthetic */ FeedRankingViewModel copy$default(FeedRankingViewModel feedRankingViewModel, boolean z, String str, String str2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = feedRankingViewModel.shouldTriggerFeedRefresh;
        }
        if ((i & 2) != 0) {
            str = feedRankingViewModel.rankingPrompt;
        }
        if ((i & 4) != 0) {
            str2 = feedRankingViewModel.searchKeywords;
        }
        if ((i & 8) != 0) {
            z2 = feedRankingViewModel.shouldTriggerSearch;
        }
        C18P.A1I(str, str2);
        return new FeedRankingViewModel(z, str, str2, z2);
    }

    public final boolean component1() {
        return this.shouldTriggerFeedRefresh;
    }

    public final String component2() {
        return this.rankingPrompt;
    }

    public final String component3() {
        return this.searchKeywords;
    }

    public final boolean component4() {
        return this.shouldTriggerSearch;
    }

    public final FeedRankingViewModel copy(boolean z, String str, String str2, boolean z2) {
        C18P.A1I(str, str2);
        return new FeedRankingViewModel(z, str, str2, z2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedRankingViewModel) {
                FeedRankingViewModel feedRankingViewModel = (FeedRankingViewModel) obj;
                if (this.shouldTriggerFeedRefresh != feedRankingViewModel.shouldTriggerFeedRefresh || !C24750yX.areEqual(this.rankingPrompt, feedRankingViewModel.rankingPrompt) || !C24750yX.areEqual(this.searchKeywords, feedRankingViewModel.searchKeywords) || this.shouldTriggerSearch != feedRankingViewModel.shouldTriggerSearch) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getRankingPrompt() {
        return this.rankingPrompt;
    }

    public final String getSearchKeywords() {
        return this.searchKeywords;
    }

    public final boolean getShouldTriggerFeedRefresh() {
        return this.shouldTriggerFeedRefresh;
    }

    public final boolean getShouldTriggerSearch() {
        return this.shouldTriggerSearch;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.searchKeywords, AnonymousClass001.A04(this.rankingPrompt, AbstractC93734aB.A06(this.shouldTriggerFeedRefresh))), this.shouldTriggerSearch);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FeedRankingViewModel(shouldTriggerFeedRefresh=");
        sbA0k.append(this.shouldTriggerFeedRefresh);
        sbA0k.append(", rankingPrompt=");
        sbA0k.append(this.rankingPrompt);
        sbA0k.append(", searchKeywords=");
        sbA0k.append(this.searchKeywords);
        sbA0k.append(", shouldTriggerSearch=");
        sbA0k.append(this.shouldTriggerSearch);
        return C18P.A0o(sbA0k);
    }
}
