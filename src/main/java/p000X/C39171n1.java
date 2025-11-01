package p000X;

import java.io.Serializable;

/* renamed from: X.1n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39171n1 implements Comparable, Serializable {
    public static final C39171n1 A00 = new C39171n1(null, null, null, 0, 0, 0);
    public static final long serialVersionUID = 1;
    public final String _artifactId;
    public final String _groupId;
    public final int _majorVersion;
    public final int _minorVersion;
    public final int _patchLevel;
    public final String _snapshotInfo;

    public C39171n1(String str, String str2, String str3, int i, int i2, int i3) {
        this._majorVersion = i;
        this._minorVersion = i2;
        this._patchLevel = i3;
        this._snapshotInfo = str;
        this._groupId = str2 == null ? "" : str2;
        this._artifactId = str3 == null ? "" : str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C39171n1 c39171n1 = (C39171n1) obj;
        if (c39171n1 != this) {
            int iCompareTo = this._groupId.compareTo(c39171n1._groupId);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = this._artifactId.compareTo(c39171n1._artifactId);
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            int i = this._majorVersion - c39171n1._majorVersion;
            if (i != 0) {
                return i;
            }
            int i2 = this._minorVersion - c39171n1._minorVersion;
            if (i2 != 0) {
                return i2;
            }
            int i3 = this._patchLevel - c39171n1._patchLevel;
            if (i3 != 0) {
                return i3;
            }
            String str = this._snapshotInfo;
            if (str != null) {
                boolean z = str.isEmpty() ? false : true;
                String str2 = c39171n1._snapshotInfo;
                if (str2 != null) {
                    boolean z2 = str2.isEmpty() ? false : true;
                    if (z) {
                        if (z2) {
                            return str.compareTo(str2);
                        }
                        return -1;
                    }
                    if (z2) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C39171n1 c39171n1 = (C39171n1) obj;
                if (c39171n1._majorVersion != this._majorVersion || c39171n1._minorVersion != this._minorVersion || c39171n1._patchLevel != this._patchLevel || !AbstractC57752iI.A00(c39171n1._snapshotInfo, this._snapshotInfo) || !c39171n1._artifactId.equals(this._artifactId) || !c39171n1._groupId.equals(this._groupId)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this._artifactId.hashCode() ^ this._groupId.hashCode()) ^ (((C18P.A05(this._snapshotInfo) + this._majorVersion) - this._minorVersion) + this._patchLevel);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this._majorVersion);
        sbA0k.append('.');
        sbA0k.append(this._minorVersion);
        sbA0k.append('.');
        sbA0k.append(this._patchLevel);
        String str = this._snapshotInfo;
        if (str != null && !str.isEmpty()) {
            sbA0k.append('-');
            sbA0k.append(str);
        }
        return sbA0k.toString();
    }
}
