package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class GenAIViewModels extends C0JW {

    @SerializedName("feed_ranking_view_model")
    public final FeedRankingViewModel feedRankingViewModel;

    @SerializedName("imagine_view_model")
    public final ImagineViewModel imagineViewModel;

    @SerializedName("memory_notifications_view_model")
    public final MemoryNotificationsViewModel memoryNotificationsViewModel;

    @SerializedName("memory_update_view_model")
    public final MemoryUpdateViewModel memoryUpdateViewModel;

    @SerializedName("reels_view_model")
    public final ReelsViewModel reelsViewModel;

    @SerializedName("search_view_model")
    public final SearchViewModel searchViewModel;

    @SerializedName("streaming_state_view_model")
    public final StreamingStateViewModel streamingStateViewModel;

    @SerializedName("studio_transparency_view_model")
    public final TransparencyViewModel transparencyViewModel;

    public GenAIViewModels(ImagineViewModel imagineViewModel, ReelsViewModel reelsViewModel, SearchViewModel searchViewModel, MemoryUpdateViewModel memoryUpdateViewModel, TransparencyViewModel transparencyViewModel, MemoryNotificationsViewModel memoryNotificationsViewModel, StreamingStateViewModel streamingStateViewModel, FeedRankingViewModel feedRankingViewModel) {
        this.imagineViewModel = imagineViewModel;
        this.reelsViewModel = reelsViewModel;
        this.searchViewModel = searchViewModel;
        this.memoryUpdateViewModel = memoryUpdateViewModel;
        this.transparencyViewModel = transparencyViewModel;
        this.memoryNotificationsViewModel = memoryNotificationsViewModel;
        this.streamingStateViewModel = streamingStateViewModel;
        this.feedRankingViewModel = feedRankingViewModel;
    }

    public static /* synthetic */ GenAIViewModels copy$default(GenAIViewModels genAIViewModels, ImagineViewModel imagineViewModel, ReelsViewModel reelsViewModel, SearchViewModel searchViewModel, MemoryUpdateViewModel memoryUpdateViewModel, TransparencyViewModel transparencyViewModel, MemoryNotificationsViewModel memoryNotificationsViewModel, StreamingStateViewModel streamingStateViewModel, FeedRankingViewModel feedRankingViewModel, int i, Object obj) {
        FeedRankingViewModel feedRankingViewModel2 = feedRankingViewModel;
        StreamingStateViewModel streamingStateViewModel2 = streamingStateViewModel;
        MemoryNotificationsViewModel memoryNotificationsViewModel2 = memoryNotificationsViewModel;
        TransparencyViewModel transparencyViewModel2 = transparencyViewModel;
        MemoryUpdateViewModel memoryUpdateViewModel2 = memoryUpdateViewModel;
        SearchViewModel searchViewModel2 = searchViewModel;
        ReelsViewModel reelsViewModel2 = reelsViewModel;
        ImagineViewModel imagineViewModel2 = imagineViewModel;
        if ((i & 1) != 0) {
            imagineViewModel2 = genAIViewModels.imagineViewModel;
        }
        if ((i & 2) != 0) {
            reelsViewModel2 = genAIViewModels.reelsViewModel;
        }
        if ((i & 4) != 0) {
            searchViewModel2 = genAIViewModels.searchViewModel;
        }
        if ((i & 8) != 0) {
            memoryUpdateViewModel2 = genAIViewModels.memoryUpdateViewModel;
        }
        if ((i & 16) != 0) {
            transparencyViewModel2 = genAIViewModels.transparencyViewModel;
        }
        if ((i & 32) != 0) {
            memoryNotificationsViewModel2 = genAIViewModels.memoryNotificationsViewModel;
        }
        if ((i & 64) != 0) {
            streamingStateViewModel2 = genAIViewModels.streamingStateViewModel;
        }
        if ((i & 128) != 0) {
            feedRankingViewModel2 = genAIViewModels.feedRankingViewModel;
        }
        return new GenAIViewModels(imagineViewModel2, reelsViewModel2, searchViewModel2, memoryUpdateViewModel2, transparencyViewModel2, memoryNotificationsViewModel2, streamingStateViewModel2, feedRankingViewModel2);
    }

    public final ImagineViewModel component1() {
        return this.imagineViewModel;
    }

    public final ReelsViewModel component2() {
        return this.reelsViewModel;
    }

    public final SearchViewModel component3() {
        return this.searchViewModel;
    }

    public final MemoryUpdateViewModel component4() {
        return this.memoryUpdateViewModel;
    }

    public final TransparencyViewModel component5() {
        return this.transparencyViewModel;
    }

    public final MemoryNotificationsViewModel component6() {
        return this.memoryNotificationsViewModel;
    }

    public final StreamingStateViewModel component7() {
        return this.streamingStateViewModel;
    }

    public final FeedRankingViewModel component8() {
        return this.feedRankingViewModel;
    }

    public final GenAIViewModels copy(ImagineViewModel imagineViewModel, ReelsViewModel reelsViewModel, SearchViewModel searchViewModel, MemoryUpdateViewModel memoryUpdateViewModel, TransparencyViewModel transparencyViewModel, MemoryNotificationsViewModel memoryNotificationsViewModel, StreamingStateViewModel streamingStateViewModel, FeedRankingViewModel feedRankingViewModel) {
        return new GenAIViewModels(imagineViewModel, reelsViewModel, searchViewModel, memoryUpdateViewModel, transparencyViewModel, memoryNotificationsViewModel, streamingStateViewModel, feedRankingViewModel);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GenAIViewModels) {
                GenAIViewModels genAIViewModels = (GenAIViewModels) obj;
                if (!C24750yX.areEqual(this.imagineViewModel, genAIViewModels.imagineViewModel) || !C24750yX.areEqual(this.reelsViewModel, genAIViewModels.reelsViewModel) || !C24750yX.areEqual(this.searchViewModel, genAIViewModels.searchViewModel) || !C24750yX.areEqual(this.memoryUpdateViewModel, genAIViewModels.memoryUpdateViewModel) || !C24750yX.areEqual(this.transparencyViewModel, genAIViewModels.transparencyViewModel) || !C24750yX.areEqual(this.memoryNotificationsViewModel, genAIViewModels.memoryNotificationsViewModel) || !C24750yX.areEqual(this.streamingStateViewModel, genAIViewModels.streamingStateViewModel) || !C24750yX.areEqual(this.feedRankingViewModel, genAIViewModels.feedRankingViewModel)) {
                }
            }
            return false;
        }
        return true;
    }

    public final FeedRankingViewModel getFeedRankingViewModel() {
        return this.feedRankingViewModel;
    }

    public final ImagineViewModel getImagineViewModel() {
        return this.imagineViewModel;
    }

    public final MemoryNotificationsViewModel getMemoryNotificationsViewModel() {
        return this.memoryNotificationsViewModel;
    }

    public final MemoryUpdateViewModel getMemoryUpdateViewModel() {
        return this.memoryUpdateViewModel;
    }

    public final ReelsViewModel getReelsViewModel() {
        return this.reelsViewModel;
    }

    public final SearchViewModel getSearchViewModel() {
        return this.searchViewModel;
    }

    public final StreamingStateViewModel getStreamingStateViewModel() {
        return this.streamingStateViewModel;
    }

    public final TransparencyViewModel getTransparencyViewModel() {
        return this.transparencyViewModel;
    }

    public int hashCode() {
        return (((((((((((((AnonymousClass001.A00(this.imagineViewModel) * 31) + AnonymousClass001.A00(this.reelsViewModel)) * 31) + AnonymousClass001.A00(this.searchViewModel)) * 31) + AnonymousClass001.A00(this.memoryUpdateViewModel)) * 31) + AnonymousClass001.A00(this.transparencyViewModel)) * 31) + AnonymousClass001.A00(this.memoryNotificationsViewModel)) * 31) + AnonymousClass001.A00(this.streamingStateViewModel)) * 31) + AbstractC93734aB.A02(this.feedRankingViewModel);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GenAIViewModels(imagineViewModel=");
        sbA0k.append(this.imagineViewModel);
        sbA0k.append(", reelsViewModel=");
        sbA0k.append(this.reelsViewModel);
        sbA0k.append(", searchViewModel=");
        sbA0k.append(this.searchViewModel);
        sbA0k.append(", memoryUpdateViewModel=");
        sbA0k.append(this.memoryUpdateViewModel);
        sbA0k.append(", transparencyViewModel=");
        sbA0k.append(this.transparencyViewModel);
        sbA0k.append(", memoryNotificationsViewModel=");
        sbA0k.append(this.memoryNotificationsViewModel);
        sbA0k.append(", streamingStateViewModel=");
        sbA0k.append(this.streamingStateViewModel);
        sbA0k.append(", feedRankingViewModel=");
        return AnonymousClass001.A0a(this.feedRankingViewModel, sbA0k);
    }
}
