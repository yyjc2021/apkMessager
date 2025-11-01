package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class SearchViewModel extends C0JW {

    @SerializedName("attribution_link")
    public final String attributionLink;

    @SerializedName("facepile_favicons")
    public final MediaItem[] facepileFavicons;

    @SerializedName("thumbnail_cdn_url")
    public final String[] faviconUri;

    @SerializedName("references_title")
    public final String[] referencesTitle;

    @SerializedName("search_engine")
    public final String searchEngine;

    @SerializedName("search_engine_icon_url")
    public final String searchEngineIconUrl;

    @SerializedName("search_query")
    public final String searchQuery;

    @SerializedName("search_result_uri")
    public final String[] searchResultUri;

    @SerializedName("source_url")
    public final String sourceUrl;

    @SerializedName("sources")
    public final SourceItem[] sources;

    public SearchViewModel(String[] strArr, String str, String str2, String str3, String[] strArr2, String str4, String str5, String[] strArr3, SourceItem[] sourceItemArr, MediaItem[] mediaItemArr) {
        C18O.A1N(strArr, 1, strArr2);
        C24750yX.A0G(strArr3, 8);
        this.searchResultUri = strArr;
        this.searchEngine = str;
        this.searchQuery = str2;
        this.attributionLink = str3;
        this.referencesTitle = strArr2;
        this.searchEngineIconUrl = str4;
        this.sourceUrl = str5;
        this.faviconUri = strArr3;
        this.sources = sourceItemArr;
        this.facepileFavicons = mediaItemArr;
    }

    public static /* synthetic */ SearchViewModel copy$default(SearchViewModel searchViewModel, String[] strArr, String str, String str2, String str3, String[] strArr2, String str4, String str5, String[] strArr3, SourceItem[] sourceItemArr, MediaItem[] mediaItemArr, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = searchViewModel.searchResultUri;
        }
        if ((i & 2) != 0) {
            str = searchViewModel.searchEngine;
        }
        if ((i & 4) != 0) {
            str2 = searchViewModel.searchQuery;
        }
        if ((i & 8) != 0) {
            str3 = searchViewModel.attributionLink;
        }
        if ((i & 16) != 0) {
            strArr2 = searchViewModel.referencesTitle;
        }
        if ((i & 32) != 0) {
            str4 = searchViewModel.searchEngineIconUrl;
        }
        if ((i & 64) != 0) {
            str5 = searchViewModel.sourceUrl;
        }
        if ((i & 128) != 0) {
            strArr3 = searchViewModel.faviconUri;
        }
        if ((i & 256) != 0) {
            sourceItemArr = searchViewModel.sources;
        }
        if ((i & 512) != 0) {
            mediaItemArr = searchViewModel.facepileFavicons;
        }
        return searchViewModel.copy(strArr, str, str2, str3, strArr2, str4, str5, strArr3, sourceItemArr, mediaItemArr);
    }

    public final String[] component1() {
        return this.searchResultUri;
    }

    public final MediaItem[] component10() {
        return this.facepileFavicons;
    }

    public final String component2() {
        return this.searchEngine;
    }

    public final String component3() {
        return this.searchQuery;
    }

    public final String component4() {
        return this.attributionLink;
    }

    public final String[] component5() {
        return this.referencesTitle;
    }

    public final String component6() {
        return this.searchEngineIconUrl;
    }

    public final String component7() {
        return this.sourceUrl;
    }

    public final String[] component8() {
        return this.faviconUri;
    }

    public final SourceItem[] component9() {
        return this.sources;
    }

    public final SearchViewModel copy(String[] strArr, String str, String str2, String str3, String[] strArr2, String str4, String str5, String[] strArr3, SourceItem[] sourceItemArr, MediaItem[] mediaItemArr) {
        C18O.A1M(strArr, 0, strArr2);
        C24750yX.A0G(strArr3, 7);
        return new SearchViewModel(strArr, str, str2, str3, strArr2, str4, str5, strArr3, sourceItemArr, mediaItemArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SearchViewModel) {
                SearchViewModel searchViewModel = (SearchViewModel) obj;
                if (!C24750yX.areEqual(this.searchResultUri, searchViewModel.searchResultUri) || !C24750yX.areEqual(this.searchEngine, searchViewModel.searchEngine) || !C24750yX.areEqual(this.searchQuery, searchViewModel.searchQuery) || !C24750yX.areEqual(this.attributionLink, searchViewModel.attributionLink) || !C24750yX.areEqual(this.referencesTitle, searchViewModel.referencesTitle) || !C24750yX.areEqual(this.searchEngineIconUrl, searchViewModel.searchEngineIconUrl) || !C24750yX.areEqual(this.sourceUrl, searchViewModel.sourceUrl) || !C24750yX.areEqual(this.faviconUri, searchViewModel.faviconUri) || !C24750yX.areEqual(this.sources, searchViewModel.sources) || !C24750yX.areEqual(this.facepileFavicons, searchViewModel.facepileFavicons)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAttributionLink() {
        return this.attributionLink;
    }

    public final MediaItem[] getFacepileFavicons() {
        return this.facepileFavicons;
    }

    public final String[] getFaviconUri() {
        return this.faviconUri;
    }

    public final String[] getReferencesTitle() {
        return this.referencesTitle;
    }

    public final String getSearchEngine() {
        return this.searchEngine;
    }

    public final String getSearchEngineIconUrl() {
        return this.searchEngineIconUrl;
    }

    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final String[] getSearchResultUri() {
        return this.searchResultUri;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final SourceItem[] getSources() {
        return this.sources;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Arrays.hashCode(this.searchResultUri) * 31) + C18P.A05(this.searchEngine)) * 31) + C18P.A05(this.searchQuery)) * 31) + C18P.A05(this.attributionLink)) * 31) + Arrays.hashCode(this.referencesTitle)) * 31) + C18P.A05(this.searchEngineIconUrl)) * 31) + C18P.A05(this.sourceUrl)) * 31) + Arrays.hashCode(this.faviconUri)) * 31;
        SourceItem[] sourceItemArr = this.sources;
        int iHashCode2 = (iHashCode + (sourceItemArr == null ? 0 : Arrays.hashCode(sourceItemArr))) * 31;
        MediaItem[] mediaItemArr = this.facepileFavicons;
        return iHashCode2 + (mediaItemArr != null ? Arrays.hashCode(mediaItemArr) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SearchViewModel(searchResultUri=");
        sbA0k.append(Arrays.toString(this.searchResultUri));
        sbA0k.append(", searchEngine=");
        sbA0k.append(this.searchEngine);
        sbA0k.append(", searchQuery=");
        sbA0k.append(this.searchQuery);
        sbA0k.append(", attributionLink=");
        sbA0k.append(this.attributionLink);
        sbA0k.append(", referencesTitle=");
        sbA0k.append(Arrays.toString(this.referencesTitle));
        sbA0k.append(", searchEngineIconUrl=");
        sbA0k.append(this.searchEngineIconUrl);
        sbA0k.append(", sourceUrl=");
        sbA0k.append(this.sourceUrl);
        sbA0k.append(", faviconUri=");
        sbA0k.append(Arrays.toString(this.faviconUri));
        sbA0k.append(", sources=");
        sbA0k.append(Arrays.toString(this.sources));
        sbA0k.append(", facepileFavicons=");
        return AbstractC22360AkL.A0t(Arrays.toString(this.facepileFavicons), sbA0k);
    }
}
