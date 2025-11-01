package com.facebook.xapp.messaging.generativeai.suggestions.model;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC22042Aee;

/* loaded from: classes5.dex */
public final class GeneratedStickerSuggestion extends C0JW implements InterfaceC22042Aee {

    @SerializedName("prompt_text")
    public final String prompt;

    @SerializedName("image_url")
    public final String uri;

    public GeneratedStickerSuggestion(String str, String str2) {
        C18P.A1I(str, str2);
        this.prompt = str;
        this.uri = str2;
    }

    public static /* synthetic */ GeneratedStickerSuggestion copy$default(GeneratedStickerSuggestion generatedStickerSuggestion, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = generatedStickerSuggestion.prompt;
        }
        if ((i & 2) != 0) {
            str2 = generatedStickerSuggestion.uri;
        }
        C24750yX.A0I(str, str2);
        return new GeneratedStickerSuggestion(str, str2);
    }

    public final String component1() {
        return this.prompt;
    }

    public final String component2() {
        return this.uri;
    }

    public final GeneratedStickerSuggestion copy(String str, String str2) {
        C24750yX.A0I(str, str2);
        return new GeneratedStickerSuggestion(str, str2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GeneratedStickerSuggestion) {
                GeneratedStickerSuggestion generatedStickerSuggestion = (GeneratedStickerSuggestion) obj;
                if (!C24750yX.areEqual(this.prompt, generatedStickerSuggestion.prompt) || !C24750yX.areEqual(this.uri, generatedStickerSuggestion.uri)) {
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

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.uri, AbstractC93734aB.A03(this.prompt));
    }

    public String toString() {
        return super.toString();
    }
}
