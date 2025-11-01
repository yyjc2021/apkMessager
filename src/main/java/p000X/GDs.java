package p000X;

import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class GDs {
    public final C37991kY A00 = (C37991kY) AbstractC272018e.A05(98420);
    public final C0M4 A01 = AbstractC93744aC.A0G();

    public ImmutableList A00(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return ImmutableList.m410of();
        }
        try {
            ImmutableList immutableList = (ImmutableList) this.A00.A0S(str, ImmutableList.class);
            return immutableList == null ? ImmutableList.m410of() : immutableList;
        } catch (IOException e) {
            C18N.A0I(this.A01).softReport("DbThreadThemeSerialization", AbstractC10760Rg.A0Z("Failed to deserialize theme gradient colors: ", str), e);
            return ImmutableList.m410of();
        }
    }

    public ImmutableList A01(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return ImmutableList.m410of();
        }
        try {
            ImmutableList immutableList = (ImmutableList) this.A00.A0N(new FGW(this), str);
            return immutableList == null ? ImmutableList.m410of() : immutableList;
        } catch (IOException e) {
            C18N.A0I(this.A01).softReport("DbThreadThemeSerialization", AbstractC10760Rg.A0Z("Failed to deserialize theme strings list: ", str), e);
            return ImmutableList.m410of();
        }
    }

    public String A02(ImmutableList immutableList) {
        String strA0T = null;
        if (C0DB.A01(immutableList)) {
            return null;
        }
        try {
            strA0T = this.A00.A0T(immutableList);
            return strA0T;
        } catch (AbstractC79203mA e) {
            C18N.A0I(this.A01).softReport("DbThreadThemeSerialization", "Failed to serialize theme gradient colors.", e);
            return strA0T;
        }
    }

    public String A03(ImmutableList immutableList) {
        String strA0T = null;
        if (C0DB.A01(immutableList)) {
            return null;
        }
        try {
            strA0T = this.A00.A0T(immutableList);
            return strA0T;
        } catch (AbstractC79203mA e) {
            C18N.A0I(this.A01).softReport("DbThreadThemeSerialization", "Failed to serialize theme strings list.", e);
            return strA0T;
        }
    }
}
