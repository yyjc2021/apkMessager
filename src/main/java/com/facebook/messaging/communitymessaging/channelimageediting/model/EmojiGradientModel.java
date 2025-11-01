package com.facebook.messaging.communitymessaging.channelimageediting.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.C18O;
import p000X.C18P;
import p000X.C27816D5r;
import p000X.E6N;

/* loaded from: classes6.dex */
public final class EmojiGradientModel implements E6N {
    public static final C27816D5r Companion = new C27816D5r();
    public final String emoji;
    public final List hexGradientColors;

    /* renamed from: id */
    public final String f3530id;
    public final ImmutableList integerGradientColors;

    @JsonCreator
    public EmojiGradientModel(@JsonProperty("emoji") String str, @JsonProperty("gradient") List list) {
        C18P.A1I(str, list);
        this.emoji = str;
        this.hexGradientColors = list;
        this.integerGradientColors = C27816D5r.A00(list);
        this.f3530id = AbstractC10760Rg.A0Z(str, C18O.A0j(", ", list, null));
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final List getHexGradientColors() {
        return this.hexGradientColors;
    }

    public String getId() {
        return this.f3530id;
    }

    public final ImmutableList getIntegerGradientColors() {
        return this.integerGradientColors;
    }

    public final boolean isValid() {
        int length = this.emoji.length();
        return 1 <= length && length < 3 && this.integerGradientColors.size() > 1;
    }
}
