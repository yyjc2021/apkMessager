package p000X;

import com.facebook.dialtone.whitelist.DialtoneWhitelistRegexes;
import java.util.List;

/* renamed from: X.IxH */
/* loaded from: classes8.dex */
public enum EnumC39934IxH {
    A01("FACEWEB", DialtoneWhitelistRegexes.A05, 0),
    A02("PHOTO", DialtoneWhitelistRegexes.A06, 1),
    A03("URI", DialtoneWhitelistRegexes.A07, 2),
    A04("VIDEO", DialtoneWhitelistRegexes.A04, 3);

    public C28471Ev mMobileConfigExperimentalSpecifier;
    public C28471Ev mMobileConfigSpecifier;
    public List mWhitePatternList;

    EnumC39934IxH(String str, List list, int i) {
        this.mMobileConfigSpecifier = c28471Ev;
        this.mWhitePatternList = list;
        this.mMobileConfigExperimentalSpecifier = c28471Ev;
    }
}
