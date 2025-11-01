package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.6Lc */
/* loaded from: classes4.dex */
public final class C132496Lc {
    public final long A00;
    public final Uri A01;
    public final QQA A02;
    public final ImmutableList A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final List A07;

    @Deprecated
    public final List A08;

    /* JADX WARN: Multi-variable type inference failed */
    public C132496Lc(Uri uri, QQA qqa, ImmutableList immutableList, Object obj, String str, String str2, List list, long j) {
        this.A01 = uri;
        this.A06 = AbstractC116985ea.A03(str);
        this.A02 = qqa;
        this.A07 = list;
        this.A05 = str2;
        this.A03 = immutableList;
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i = 0; i < immutableList.size(); i++) {
            C157257Zc c157257Zc = (C157257Zc) immutableList.get(i);
            Uri uri2 = c157257Zc.A02;
            String str3 = c157257Zc.A06;
            String str4 = c157257Zc.A05;
            int i2 = c157257Zc.A01;
            int i3 = c157257Zc.A00;
            builder.add((Object) new C7C6(uri2, c157257Zc.A03, c157257Zc.A04, str4, str3, i3, i2));
        }
        this.A08 = builder.build();
        this.A04 = obj;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C132496Lc) {
                C132496Lc c132496Lc = (C132496Lc) obj;
                if (!this.A01.equals(c132496Lc.A01) || !AbstractC57752iI.A00(this.A06, c132496Lc.A06) || !AbstractC57752iI.A00(this.A02, c132496Lc.A02) || !this.A07.equals(c132496Lc.A07) || !AbstractC57752iI.A00(this.A05, c132496Lc.A05) || !this.A03.equals(c132496Lc.A03) || !AbstractC57752iI.A00(this.A04, c132496Lc.A04) || this.A00 != c132496Lc.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (int) (((AnonymousClass002.A03(this.A03, (((((((C18N.A06(this.A01) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A02)) * 31 * 31) + this.A07.hashCode()) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A02(this.A04)) * 31) + this.A00);
    }
}
