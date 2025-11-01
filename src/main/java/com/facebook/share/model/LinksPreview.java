package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p000X.AbstractC38141kx;
import p000X.AbstractC79203mA;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C37991kY;
import p000X.C44839L7x;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public class LinksPreview implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(65);

    @JsonProperty("caption")
    public String caption;

    @JsonProperty("description")
    public String description;

    @JsonProperty("href")
    public String href;

    @JsonProperty("media")
    public List<Media> media;

    @JsonProperty("misinformation_data")
    public MisinformationData misinformationData;

    @JsonProperty("name")
    public String name;

    @JsonProperty("properties")
    public Map<String, String> properties;

    @JsonProperty("share_scrape_data")
    public String shareScrapeData;

    public LinksPreview(Parcel parcel) {
        this.href = parcel.readString();
        this.name = parcel.readString();
        this.caption = parcel.readString();
        this.description = parcel.readString();
        this.media = C18O.A0p(parcel, Media.class);
        this.misinformationData = (MisinformationData) C18O.A07(parcel, MisinformationData.class);
        this.properties = parcel.readHashMap(String.class.getClassLoader());
        this.shareScrapeData = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @JsonIgnore
    public String A00() {
        List<Media> list = this.media;
        if (list == null) {
            return null;
        }
        for (Media media : list) {
            String str = media.type;
            if ("image".equals(str)) {
                return media.src;
            }
            if ("song".equals(str)) {
                String str2 = media.previewImage;
                if (!Platform.stringIsNullOrEmpty(str2)) {
                    return str2;
                }
            }
        }
        return null;
    }

    @JsonIgnore
    public String A01() {
        String str;
        AbstractC38141kx abstractC38141kxA0G;
        if (this.shareScrapeData != null) {
            C37991kY c37991kYA00 = C37991kY.A00();
            try {
                AbstractC38141kx abstractC38141kxA0G2 = c37991kYA00.A0F(this.shareScrapeData).A0G("share_params");
                if (abstractC38141kxA0G2 != null && (abstractC38141kxA0G = abstractC38141kxA0G2.A0G("external_img")) != null) {
                    AbstractC38141kx abstractC38141kxA0G3 = c37991kYA00.A0F(abstractC38141kxA0G.A0L()).A0G("src");
                    if (abstractC38141kxA0G3 != null) {
                        return abstractC38141kxA0G3.A0L();
                    }
                }
                return A00();
            } catch (AbstractC79203mA e) {
                e = e;
                str = "Unexpected error when processing json object: %s";
                C18960nH.A0Q("LinksPreview", e, str);
                return A00();
            } catch (IOException e2) {
                e = e2;
                str = "Unexpected IO error: %s";
                C18960nH.A0Q("LinksPreview", e, str);
                return A00();
            }
        }
        return A00();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.href);
        parcel.writeString(this.name);
        parcel.writeString(this.caption);
        parcel.writeString(this.description);
        parcel.writeList(this.media);
        parcel.writeParcelable(this.misinformationData, i);
        parcel.writeMap(this.properties);
        parcel.writeString(this.shareScrapeData);
    }

    @AutoGenJsonDeserializer
    public class Media implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C44839L7x(66);

        @JsonProperty("artist")
        public String artist;

        @JsonProperty(Property.ICON_TEXT_FIT_HEIGHT)
        public int height;

        @JsonProperty("preview_img")
        public String previewImage;

        @JsonProperty("src")
        public String src;

        @JsonProperty("type")
        public String type;

        @JsonProperty(Property.ICON_TEXT_FIT_WIDTH)
        public int width;

        public Media(Parcel parcel) {
            this.type = parcel.readString();
            this.src = parcel.readString();
            this.previewImage = parcel.readString();
            this.artist = parcel.readString();
            this.width = parcel.readInt();
            this.height = parcel.readInt();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return this.src;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.type);
            parcel.writeString(this.src);
            parcel.writeString(this.previewImage);
            parcel.writeString(this.artist);
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
        }

        public Media() {
            this.type = null;
            this.src = null;
            this.previewImage = null;
            this.artist = null;
            this.width = 0;
            this.height = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }

    @AutoGenJsonDeserializer
    public class MisinformationAction implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C44839L7x(67);

        @JsonProperty("action_type")
        public final String actionType;

        @JsonProperty("subtitle")
        public final String subtitle;

        @JsonProperty("title")
        public final String title;

        @JsonProperty(TraceFieldType.Uri)
        public final String uri;

        public MisinformationAction(Parcel parcel) {
            this.actionType = parcel.readString();
            this.uri = parcel.readString();
            this.title = parcel.readString();
            this.subtitle = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.actionType);
            parcel.writeString(this.uri);
            parcel.writeString(this.title);
            parcel.writeString(this.subtitle);
        }

        public MisinformationAction() {
            this.actionType = null;
            this.uri = null;
            this.title = null;
            this.subtitle = null;
        }
    }

    @AutoGenJsonDeserializer
    public class MisinformationData implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C44839L7x(68);

        @JsonProperty("actions")
        public final ImmutableList<MisinformationAction> actions;

        @JsonProperty("alert_description")
        public final String alertDescription;

        @JsonProperty("cta_text")
        public final String ctaText;

        @JsonProperty("dispute_form_uri")
        public final String disputeFormUri;

        @JsonProperty("dispute_text")
        public final String disputeText;

        @JsonProperty("link_type")
        public final String linkType;

        @JsonProperty("reshare_alert_title")
        public final String reshareAlertTitle;

        @JsonProperty("subtitle")
        public final String subtitle;

        @JsonProperty("title")
        public final String title;

        @JsonProperty("url")
        public final String url;

        public MisinformationData(Parcel parcel) {
            this.title = parcel.readString();
            this.url = parcel.readString();
            this.linkType = parcel.readString();
            this.subtitle = parcel.readString();
            this.ctaText = parcel.readString();
            this.alertDescription = parcel.readString();
            this.reshareAlertTitle = parcel.readString();
            this.disputeText = parcel.readString();
            this.disputeFormUri = parcel.readString();
            this.actions = C51T.A00(parcel, MisinformationAction.CREATOR);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.title);
            parcel.writeString(this.url);
            parcel.writeString(this.linkType);
            parcel.writeString(this.subtitle);
            parcel.writeString(this.ctaText);
            parcel.writeString(this.alertDescription);
            parcel.writeString(this.reshareAlertTitle);
            parcel.writeString(this.disputeText);
            parcel.writeString(this.disputeFormUri);
            parcel.writeTypedList(this.actions);
        }

        public MisinformationData() {
            this.title = null;
            this.url = null;
            this.linkType = null;
            this.subtitle = null;
            this.ctaText = null;
            this.alertDescription = null;
            this.reshareAlertTitle = null;
            this.disputeText = null;
            this.disputeFormUri = null;
            this.actions = ImmutableList.m410of();
        }
    }

    public LinksPreview() {
        this.href = null;
        this.name = null;
        this.caption = null;
        this.description = null;
        this.media = Collections.emptyList();
        this.misinformationData = null;
        this.properties = Collections.emptyMap();
        this.shareScrapeData = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
