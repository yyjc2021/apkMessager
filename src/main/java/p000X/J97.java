package p000X;

import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;

/* loaded from: classes8.dex */
public final class J97 {
    public C36884Het A00;
    public ComponentQueryDiskCacheRecord A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J97) {
                J97 j97 = (J97) obj;
                if (!C24750yX.areEqual(this.A01, j97.A01) || !C24750yX.areEqual(this.A00, j97.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A00(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComponentQueryDiskCacheResponse(cacheRecord=");
        sbA0k.append(this.A01);
        sbA0k.append(", summary=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
