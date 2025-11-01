package com.facebook.xapp.messaging.generativeai.suggestions.model;

import android.graphics.drawable.Drawable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC22042Aee;

/* loaded from: classes5.dex */
public final class GeneratedThemeSuggestion extends C0JW implements InterfaceC22042Aee {

    @SerializedName("prompt_text")
    public final String prompt;
    public final Drawable themeDrawable;

    @SerializedName("image_url")
    public final String uri;

    public GeneratedThemeSuggestion(String str, String str2, Drawable drawable) {
        C18P.A1I(str, str2);
        this.prompt = str;
        this.uri = str2;
        this.themeDrawable = drawable;
    }

    public static /* synthetic */ GeneratedThemeSuggestion copy$default(GeneratedThemeSuggestion generatedThemeSuggestion, String str, String str2, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = generatedThemeSuggestion.prompt;
        }
        if ((i & 2) != 0) {
            str2 = generatedThemeSuggestion.uri;
        }
        if ((i & 4) != 0) {
            drawable = generatedThemeSuggestion.themeDrawable;
        }
        return generatedThemeSuggestion.copy(str, str2, drawable);
    }

    public final String component1() {
        return this.prompt;
    }

    public final String component2() {
        return this.uri;
    }

    public final Drawable component3() {
        return this.themeDrawable;
    }

    public final GeneratedThemeSuggestion copy(String str, String str2, Drawable drawable) {
        C24750yX.A0I(str, str2);
        return new GeneratedThemeSuggestion(str, str2, drawable);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GeneratedThemeSuggestion) {
                GeneratedThemeSuggestion generatedThemeSuggestion = (GeneratedThemeSuggestion) obj;
                if (!C24750yX.areEqual(this.prompt, generatedThemeSuggestion.prompt) || !C24750yX.areEqual(this.uri, generatedThemeSuggestion.uri) || !C24750yX.areEqual(this.themeDrawable, generatedThemeSuggestion.themeDrawable)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    @Override // p000X.InterfaceC22042Aee
    public String getPromptText() {
        return this.prompt;
    }

    public final Drawable getThemeDrawable() {
        return this.themeDrawable;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.uri, AbstractC93734aB.A03(this.prompt)) + AnonymousClass001.A00(this.themeDrawable);
    }

    public String toString() {
        return super.toString();
    }

    public /* synthetic */ GeneratedThemeSuggestion(String str, String str2, Drawable drawable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : drawable);
    }
}
