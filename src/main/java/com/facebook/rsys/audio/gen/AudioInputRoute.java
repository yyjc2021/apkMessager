package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioInputRoute {
    public static long sMcfTypeId;
    public final String identifier;
    public final String name;
    public static final AudioInputRoute DEFAULT = new AudioInputRoute("default_audio_input_route", "Default audio input route");
    public static InterfaceC881448s CONVERTER = new C187028r1(6);

    public AudioInputRoute(String str, String str2) {
        if (str == null) {
            C1RM.A00(str);
        } else {
            if (str2 != null) {
                this.identifier = str;
                this.name = str2;
                return;
            }
            C1RM.A00(str2);
        }
        throw C0RU.createAndThrow();
    }

    public static native AudioInputRoute createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioInputRoute) {
                AudioInputRoute audioInputRoute = (AudioInputRoute) obj;
                if (!this.identifier.equals(audioInputRoute.identifier) || !this.name.equals(audioInputRoute.name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.name, AnonymousClass001.A04(this.identifier, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A12("AudioInputRoute{identifier=", this.identifier, ",name=", this.name, "}");
    }
}
