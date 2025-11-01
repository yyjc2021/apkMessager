package com.facebook.messaging.montage.model.art;

/* loaded from: classes8.dex */
public final class PlaceholderItem extends BaseItem {
    @Override // com.facebook.messaging.montage.model.art.BaseItem
    public long A01() {
        String str = this.A09;
        if (str == null) {
            return 0L;
        }
        return Long.parseLong(str);
    }
}
