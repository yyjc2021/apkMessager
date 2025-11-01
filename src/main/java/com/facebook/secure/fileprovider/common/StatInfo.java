package com.facebook.secure.fileprovider.common;

import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class StatInfo {
    public long device;
    public long inode;
    public int ownerGid;
    public int ownerUid;

    public static StatInfo newInstance(int i, int i2, long j, long j2) {
        return new StatInfo(i, i2, j, j2);
    }

    public StatInfo(int i, int i2, long j, long j2) {
        this.ownerUid = i;
        this.ownerGid = i2;
        this.inode = j;
        this.device = j2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Stat{ownerUid=");
        sbA0k.append(this.ownerUid);
        sbA0k.append(",ownerGid=");
        sbA0k.append(this.ownerGid);
        sbA0k.append(",inode=");
        sbA0k.append(this.inode);
        sbA0k.append(",device=");
        sbA0k.append(this.device);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
