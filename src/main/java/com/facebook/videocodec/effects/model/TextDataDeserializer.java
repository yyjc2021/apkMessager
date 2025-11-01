package com.facebook.videocodec.effects.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.videocodec.effects.model.TextData;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class TextDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public TextDataDeserializer() {
        this.A00 = TextData.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (TextDataDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == 3530753) {
                    if (str.equals("size")) {
                        fbJsonFieldA0B = C18Q.A0A(TextData.class, "fontSize");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 110256358) {
                    if (iHashCode == 365503764 && str.equals("fontPath")) {
                        fbJsonFieldA0B = C18Q.A0A(TextData.class, "fontPath");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("texts")) {
                        fbJsonFieldA0B = FbJsonField.jsonField(TextData.class.getDeclaredField("_texts"), TextData.Text.class, (AbstractC64452vz) null);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
