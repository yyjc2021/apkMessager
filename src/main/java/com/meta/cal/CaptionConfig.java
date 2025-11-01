package com.meta.cal;

import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public final class CaptionConfig {
    public final String authToken;
    public final byte captionOnDeviceModelIndex;
    public final CaptionServerEndpoint endpoint;
    public final String extraSupportedLanguages;
    public final boolean languageIdentifierEnabled;
    public final boolean profanityRedactionEnabled;
    public final boolean renderDebugInfoEnabled;
    public final boolean serverEnabled;

    public CaptionConfig(String str, byte b, boolean z, boolean z2, boolean z3, boolean z4, CaptionServerEndpoint captionServerEndpoint, String str2) {
        this.authToken = str;
        this.captionOnDeviceModelIndex = b;
        this.profanityRedactionEnabled = z;
        this.languageIdentifierEnabled = z2;
        this.renderDebugInfoEnabled = z3;
        this.serverEnabled = z4;
        this.endpoint = captionServerEndpoint;
        this.extraSupportedLanguages = str2;
    }

    public String getAuthToken() {
        return this.authToken;
    }

    public byte getCaptionOnDeviceModelIndex() {
        return this.captionOnDeviceModelIndex;
    }

    public CaptionServerEndpoint getEndpoint() {
        return this.endpoint;
    }

    public String getExtraSupportedLanguages() {
        return this.extraSupportedLanguages;
    }

    public boolean getLanguageIdentifierEnabled() {
        return this.languageIdentifierEnabled;
    }

    public boolean getProfanityRedactionEnabled() {
        return this.profanityRedactionEnabled;
    }

    public boolean getRenderDebugInfoEnabled() {
        return this.renderDebugInfoEnabled;
    }

    public boolean getServerEnabled() {
        return this.serverEnabled;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CaptionConfig{authToken=");
        sbA0k.append(this.authToken);
        sbA0k.append(",captionOnDeviceModelIndex=");
        sbA0k.append((int) this.captionOnDeviceModelIndex);
        sbA0k.append(",profanityRedactionEnabled=");
        sbA0k.append(this.profanityRedactionEnabled);
        sbA0k.append(",languageIdentifierEnabled=");
        sbA0k.append(this.languageIdentifierEnabled);
        sbA0k.append(",renderDebugInfoEnabled=");
        sbA0k.append(this.renderDebugInfoEnabled);
        sbA0k.append(",serverEnabled=");
        sbA0k.append(this.serverEnabled);
        sbA0k.append(",endpoint=");
        sbA0k.append(this.endpoint);
        sbA0k.append(",extraSupportedLanguages=");
        return AbstractC165647oU.A0b(this.extraSupportedLanguages, sbA0k);
    }
}
