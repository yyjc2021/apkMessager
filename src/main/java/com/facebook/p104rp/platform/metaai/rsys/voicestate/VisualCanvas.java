package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C26569Cfs;
import p000X.CIZ;

/* loaded from: classes6.dex */
public final class VisualCanvas extends C0JW {
    public static final C26569Cfs Companion = new C26569Cfs();

    @SerializedName("avatar_animation")
    public final CIZ avatarAnimation;

    @SerializedName("background_animation")
    public final String backgroundAnimation;

    @SerializedName("background_img_url")
    public final String backgroundImageUrl;

    @SerializedName("background_video_url")
    public final String backgroundVideoUrl;

    @SerializedName("current_chapter_index")
    public final Integer currentChapterIndex;

    @SerializedName("current_facts")
    public final CurrentFacts currentFacts;

    @SerializedName("reset_all")
    public final Boolean resetAll;

    @SerializedName("total_chapters")
    public final Integer totalChapters;

    @SerializedName("trigger")
    public final Trigger trigger;

    @SerializedName("uuid")
    public final String uuid;

    public /* synthetic */ VisualCanvas(Trigger trigger, String str, String str2, String str3, String str4, CIZ ciz, Integer num, Integer num2, CurrentFacts currentFacts, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : trigger, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : ciz, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : num2, (i & 256) != 0 ? null : currentFacts, (i & 512) == 0 ? bool : null);
    }

    public static /* synthetic */ VisualCanvas copy$default(VisualCanvas visualCanvas, Trigger trigger, String str, String str2, String str3, String str4, CIZ ciz, Integer num, Integer num2, CurrentFacts currentFacts, Boolean bool, int i, Object obj) {
        Boolean bool2 = bool;
        CurrentFacts currentFacts2 = currentFacts;
        Integer num3 = num2;
        Integer num4 = num;
        CIZ ciz2 = ciz;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        String str8 = str;
        Trigger trigger2 = trigger;
        if ((i & 1) != 0) {
            trigger2 = visualCanvas.trigger;
        }
        if ((i & 2) != 0) {
            str8 = visualCanvas.uuid;
        }
        if ((i & 4) != 0) {
            str7 = visualCanvas.backgroundImageUrl;
        }
        if ((i & 8) != 0) {
            str6 = visualCanvas.backgroundVideoUrl;
        }
        if ((i & 16) != 0) {
            str5 = visualCanvas.backgroundAnimation;
        }
        if ((i & 32) != 0) {
            ciz2 = visualCanvas.avatarAnimation;
        }
        if ((i & 64) != 0) {
            num4 = visualCanvas.currentChapterIndex;
        }
        if ((i & 128) != 0) {
            num3 = visualCanvas.totalChapters;
        }
        if ((i & 256) != 0) {
            currentFacts2 = visualCanvas.currentFacts;
        }
        if ((i & 512) != 0) {
            bool2 = visualCanvas.resetAll;
        }
        return new VisualCanvas(trigger2, str8, str7, str6, str5, ciz2, num4, num3, currentFacts2, bool2);
    }

    public final Trigger component1() {
        return this.trigger;
    }

    public final Boolean component10() {
        return this.resetAll;
    }

    public final String component2() {
        return this.uuid;
    }

    public final String component3() {
        return this.backgroundImageUrl;
    }

    public final String component4() {
        return this.backgroundVideoUrl;
    }

    public final String component5() {
        return this.backgroundAnimation;
    }

    public final CIZ component6() {
        return this.avatarAnimation;
    }

    public final Integer component7() {
        return this.currentChapterIndex;
    }

    public final Integer component8() {
        return this.totalChapters;
    }

    public final CurrentFacts component9() {
        return this.currentFacts;
    }

    public final VisualCanvas copy(Trigger trigger, String str, String str2, String str3, String str4, CIZ ciz, Integer num, Integer num2, CurrentFacts currentFacts, Boolean bool) {
        return new VisualCanvas(trigger, str, str2, str3, str4, ciz, num, num2, currentFacts, bool);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VisualCanvas) {
                VisualCanvas visualCanvas = (VisualCanvas) obj;
                if (!C24750yX.areEqual(this.trigger, visualCanvas.trigger) || !C24750yX.areEqual(this.uuid, visualCanvas.uuid) || !C24750yX.areEqual(this.backgroundImageUrl, visualCanvas.backgroundImageUrl) || !C24750yX.areEqual(this.backgroundVideoUrl, visualCanvas.backgroundVideoUrl) || !C24750yX.areEqual(this.backgroundAnimation, visualCanvas.backgroundAnimation) || this.avatarAnimation != visualCanvas.avatarAnimation || !C24750yX.areEqual(this.currentChapterIndex, visualCanvas.currentChapterIndex) || !C24750yX.areEqual(this.totalChapters, visualCanvas.totalChapters) || !C24750yX.areEqual(this.currentFacts, visualCanvas.currentFacts) || !C24750yX.areEqual(this.resetAll, visualCanvas.resetAll)) {
                }
            }
            return false;
        }
        return true;
    }

    public final CIZ getAvatarAnimation() {
        return this.avatarAnimation;
    }

    public final String getBackgroundAnimation() {
        return this.backgroundAnimation;
    }

    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final String getBackgroundVideoUrl() {
        return this.backgroundVideoUrl;
    }

    public final Integer getCurrentChapterIndex() {
        return this.currentChapterIndex;
    }

    public final CurrentFacts getCurrentFacts() {
        return this.currentFacts;
    }

    public final Boolean getResetAll() {
        return this.resetAll;
    }

    public final Integer getTotalChapters() {
        return this.totalChapters;
    }

    public final Trigger getTrigger() {
        return this.trigger;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (((((((((((((((((AnonymousClass001.A00(this.trigger) * 31) + C18P.A05(this.uuid)) * 31) + C18P.A05(this.backgroundImageUrl)) * 31) + C18P.A05(this.backgroundVideoUrl)) * 31) + C18P.A05(this.backgroundAnimation)) * 31) + AnonymousClass001.A00(this.avatarAnimation)) * 31) + AnonymousClass001.A00(this.currentChapterIndex)) * 31) + AnonymousClass001.A00(this.totalChapters)) * 31) + AnonymousClass001.A00(this.currentFacts)) * 31) + AbstractC93734aB.A02(this.resetAll);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VisualCanvas(trigger=");
        sbA0k.append(this.trigger);
        sbA0k.append(", uuid=");
        sbA0k.append(this.uuid);
        sbA0k.append(", backgroundImageUrl=");
        sbA0k.append(this.backgroundImageUrl);
        sbA0k.append(", backgroundVideoUrl=");
        sbA0k.append(this.backgroundVideoUrl);
        sbA0k.append(", backgroundAnimation=");
        sbA0k.append(this.backgroundAnimation);
        sbA0k.append(", avatarAnimation=");
        sbA0k.append(this.avatarAnimation);
        sbA0k.append(", currentChapterIndex=");
        sbA0k.append(this.currentChapterIndex);
        sbA0k.append(", totalChapters=");
        sbA0k.append(this.totalChapters);
        sbA0k.append(", currentFacts=");
        sbA0k.append(this.currentFacts);
        sbA0k.append(", resetAll=");
        return AnonymousClass001.A0a(this.resetAll, sbA0k);
    }

    public VisualCanvas(Trigger trigger, String str, String str2, String str3, String str4, CIZ ciz, Integer num, Integer num2, CurrentFacts currentFacts, Boolean bool) {
        this.trigger = trigger;
        this.uuid = str;
        this.backgroundImageUrl = str2;
        this.backgroundVideoUrl = str3;
        this.backgroundAnimation = str4;
        this.avatarAnimation = ciz;
        this.currentChapterIndex = num;
        this.totalChapters = num2;
        this.currentFacts = currentFacts;
        this.resetAll = bool;
    }

    public VisualCanvas() {
        this(null, null, null, null, null, null, null, null, null, null);
    }
}
