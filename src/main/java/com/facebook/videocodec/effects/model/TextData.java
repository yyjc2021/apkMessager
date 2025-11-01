package com.facebook.videocodec.effects.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import p000X.AnonymousClass001;

@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public final class TextData {

    @JsonProperty("texts")
    public List<Text> _texts = AnonymousClass001.A0t();

    @JsonProperty("fontPath")
    public String fontPath;

    @JsonProperty("size")
    public int fontSize;

    @AutoGenJsonDeserializer
    public final class Text {

        /* renamed from: X */
        @JsonProperty("x")
        public float f3832X;

        /* renamed from: Y */
        @JsonProperty("y")
        public float f3833Y;

        @JsonProperty("string")
        public String string = "";
    }
}
