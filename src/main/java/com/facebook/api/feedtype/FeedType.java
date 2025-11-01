package com.facebook.api.feedtype;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AbstractC44809L6o;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C48760NRu;
import p000X.InterfaceC39441nf;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class FeedType implements Parcelable {
    public static final FeedType A03;
    public static final FeedType A04;
    public static final FeedType A05;
    public static final FeedType A06;
    public static final FeedType A07;
    public static final FeedType A08;
    public static final FeedType A09;
    public static final FeedType A0A;
    public static final FeedType A0B;
    public static final FeedType A0C;
    public static final FeedType A0D;
    public static final FeedType A0E;
    public static final FeedType A0F;
    public static final FeedType A0G;
    public static final FeedType A0H;
    public static final FeedType A0I;
    public static final FeedType A0J;
    public static final FeedType A0K;
    public static final FeedType A0L;
    public static final FeedType A0M;
    public static final FeedType A0N;
    public static final FeedType A0O;
    public static final FeedType A0P;
    public static final FeedType A0Q;
    public static final FeedType A0R;
    public static final FeedType A0S;
    public static final FeedType A0T;
    public static final FeedType A0U;
    public static final FeedType A0V;
    public static final FeedType A0W;
    public static final FeedType A0X;
    public static final FeedType A0Y;
    public static final FeedType A0Z;
    public static final FeedType A0a;
    public static final FeedType A0b;
    public static final FeedType A0c;
    public static final FeedType A0d;
    public static final FeedType A0e;
    public static final FeedType A0f;
    public static final FeedType A0g;
    public static final Parcelable.Creator CREATOR;
    public Name A00;
    public Object A01;
    public String A02;

    public final class Name implements Parcelable {
        public static final Name A02;
        public static final Name A03;
        public static final Name A04;
        public static final Name A05;
        public static final Name A06;
        public static final Name A07;
        public static final Name A08;
        public static final Name A09;
        public static final Name A0A;
        public static final Name A0B;
        public static final Name A0C;
        public static final Name A0D;
        public static final Name A0E;
        public static final Name A0F;
        public static final Name A0G;
        public static final Name A0H;
        public static final Name A0I;
        public static final Name A0J;
        public static final Name A0K;
        public static final Name A0L;
        public static final Name A0M;
        public static final Name A0N;
        public static final Name A0O;
        public static final Name A0P;
        public static final Name A0Q;
        public static final Name A0R;
        public static final Name A0S;
        public static final Parcelable.Creator CREATOR;
        public Integer A00;
        public String A01;

        static {
            Integer num = C0RG.A00;
            A0R = new Name("watch_tab_feed", num);
            A0H = new Name("fb_shorts_tab", num);
            A0Q = new Name("warion_feed", num);
            A0S = new Name("watch_topic_feed", num);
            A0N = new Name("news_feed", num);
            A0L = new Name("friendly_feed", num);
            A0M = new Name("group_feed_type", num);
            A03 = new Name("cross_group_feed_type", num);
            A0B = new Name("cross_group_feed_trending_type", num);
            A08 = new Name("cross_group_feed_popular_type", num);
            A09 = new Name("cross_group_feed_rising_type", num);
            A05 = new Name("cross_group_feed_influential_type", num);
            A06 = new Name("cross_group_feed_joined_type", num);
            A04 = new Name("cross_group_feed_explore_type", num);
            A07 = new Name("cross_group_feed_local_type", num);
            A0A = new Name("cross_group_feed_set_type", num);
            A0P = new Name("top_stories_groups_tab", num);
            A02 = new Name("biz_disco_feed", num);
            A0O = new Name("stories_tray", num);
            Integer num2 = C0RG.A0C;
            A0C = new Name("fb_shorts", num2);
            A0K = new Name("fb_shorts_warion", num2);
            A0J = new Name("fb_shorts_vod_warion", num2);
            A0I = new Name("fb_shorts_unified_tofu", num2);
            A0E = new Name("fb_shorts_in_feed_unit", num2);
            A0D = new Name("fb_shorts_following_tab", num2);
            A0F = new Name("fb_shorts_live_tab", num2);
            A0G = new Name("fb_shorts_social_tab", num2);
            CREATOR = new C48760NRu(98);
        }

        public Name(String str, Integer num) {
            this.A01 = str;
            this.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof Name)) {
                return false;
            }
            return C24750yX.areEqual(this.A01, ((Name) obj).A01);
        }

        public String toString() {
            return this.A01;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            String strA00;
            int i2;
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A01);
            switch (this.A00.intValue()) {
                case 1:
                    i2 = 245;
                    strA00 = AbstractC44809L6o.A00(i2);
                    break;
                case 2:
                    strA00 = "NO_CACHE";
                    break;
                default:
                    i2 = 218;
                    strA00 = AbstractC44809L6o.A00(i2);
                    break;
            }
            parcel.writeString(strA00);
        }
    }

    static {
        Name name = Name.A0N;
        FeedType feedTypeA00 = A00(name, "most_recent", "newsfeed_most_recent_view");
        A0R = feedTypeA00;
        A0c = A00(name, "top_stories", "native_newsfeed");
        A0a = A00(name, "seen", "native_newsfeed");
        A0D = A00(name, "favorites", "native_newsfeed");
        A0Q = A00(Name.A03, "groups_tab", "native_newsfeed");
        A0P = A00(Name.A0M, "groups_mall", "native_newsfeed");
        A0B = A00(Name.A0B, "community_tab_trending", "native_newsfeed");
        A09 = A00(Name.A09, "community_tab_rising", "native_newsfeed");
        A08 = A00(Name.A08, "community_tab_popular", "native_newsfeed");
        A05 = A00(Name.A05, "community_tab_influential", "native_newsfeed");
        A06 = A00(Name.A06, "community_tab_joined", "native_newsfeed");
        A04 = A00(Name.A04, "community_tab_explore", "native_newsfeed");
        A07 = A00(Name.A07, "community_tab_local", "native_newsfeed");
        A0A = A00(Name.A0A, "community_tab_set", "native_newsfeed");
        A0f = A00(Name.A0R, "watch_tab", "native_newsfeed");
        A0J = A00(Name.A0H, "fb_shorts_tab", "native_newsfeed");
        A0e = A00(Name.A0Q, "warion", "native_newsfeed");
        A0g = A00(Name.A0S, "watch_topic_feed", "native_newsfeed");
        A0d = A00(Name.A0P, "top_stories_groups_tab", "native_newsfeed");
        A0b = A00(Name.A0O, "stories_tray", "native_newsfeed");
        FeedType feedTypeA002 = A00(Name.A0C, "fb_shorts", "native_newsfeed");
        A0E = feedTypeA002;
        A0M = A00(Name.A0K, "fb_shorts_warion", feedTypeA002.A02);
        A0L = A00(Name.A0J, "fb_shorts_vod_warion", "native_newsfeed");
        A0K = A00(Name.A0I, "fb_shorts_unified_tofu", "native_newsfeed");
        A0G = A00(Name.A0E, "fb_shorts_in_feed_unit", "native_newsfeed");
        A0F = A00(Name.A0D, "fb_shorts_following_tab", "native_newsfeed");
        A0H = A00(Name.A0F, "fb_shorts_live_tab", "native_newsfeed");
        A0I = A00(Name.A0G, "fb_shorts_social_tab", "native_newsfeed");
        A03 = A00(Name.A02, "biz_disco_feed", "native_newsfeed");
        Name name2 = feedTypeA00.A00;
        String str = feedTypeA00.A02;
        A0S = A00(name2, "most_recent_all", str);
        A0T = A00(name2, "most_recent_favorites", str);
        A0U = A00(name2, "most_recent_friend", str);
        Name name3 = Name.A0L;
        C24750yX.A0G(name3, 2);
        FeedType feedType = new FeedType();
        feedType.A01 = "friendly_feed";
        feedType.A00 = name3;
        feedType.A02 = "friendly_feed";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0O = feedType;
        A0V = A00(name2, "most_recent_group", str);
        A0Y = A00(name2, "most_recent_page", str);
        A0Z = A00(name2, "most_recent_stories", str);
        A0X = A00(name2, "most_recent_notifications", str);
        A0W = A00(name2, "most_recent_marketplace", str);
        A0N = A00(name, "following_feed", "newsfeed_following_view");
        A0C = A00(name, "discover_feed", "newsfeed_discover_view");
        CREATOR = new C48760NRu(97);
    }

    public FeedType(Name name, Object obj, String str) {
        C24750yX.A0G(name, 2);
        this.A01 = obj;
        this.A00 = name;
        this.A02 = str == null ? "native_newsfeed" : str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static FeedType A00(Name name, Object obj, String str) {
        return new FeedType(name, obj, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof FeedType)) {
                FeedType feedType = (FeedType) obj;
                if (!C24750yX.areEqual(this.A01.toString(), feedType.A01.toString()) || !C24750yX.areEqual(this.A00, feedType.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01.toString()});
    }

    public String toString() {
        return this.A01.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Object obj = this.A01;
        if (obj instanceof InterfaceC39441nf) {
            parcel.writeInt(1);
            NQ3.A09(parcel, (InterfaceC39441nf) obj);
        } else {
            parcel.writeInt(0);
            parcel.writeValue(obj);
        }
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
