package p000X;

import com.facebook.ipc.composer.model.ComposerLaunchLoggingParams;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TN3 {
    public EnumC56748SUh A00;
    public EnumC52241Phl A01;
    public String A02;
    public Set A03;

    public TN3(ComposerLaunchLoggingParams composerLaunchLoggingParams) {
        this.A03 = AnonymousClass001.A0x();
        C2N6.A06(composerLaunchLoggingParams);
        if (composerLaunchLoggingParams == null) {
            throw AnonymousClass001.A0R("getEntryPicker");
        }
        this.A00 = composerLaunchLoggingParams.A00;
        this.A02 = composerLaunchLoggingParams.A02;
        this.A01 = composerLaunchLoggingParams.A01;
        this.A03 = new HashSet(composerLaunchLoggingParams.A03);
    }

    public void A00(EnumC56748SUh enumC56748SUh) {
        this.A00 = enumC56748SUh;
        C2N6.A07(enumC56748SUh, "entryPicker");
        if (this.A03.contains("entryPicker")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A03);
        this.A03 = hashSet;
        hashSet.add("entryPicker");
    }

    public void A01(EnumC52241Phl enumC52241Phl) {
        this.A01 = enumC52241Phl;
        C2N6.A07(enumC52241Phl, "sourceScreen");
        if (this.A03.contains("sourceScreen")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A03);
        this.A03 = hashSet;
        hashSet.add("sourceScreen");
    }

    public void A02(String str) {
        this.A02 = str;
        C2N6.A07(str, "entryPointName");
    }

    public TN3() {
        this.A03 = AnonymousClass001.A0x();
        this.A02 = "";
    }
}
