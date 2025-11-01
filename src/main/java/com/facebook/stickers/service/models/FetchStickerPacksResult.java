package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.stickers.model.StickerPack;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FetchStickerPacksResult implements Parcelable {
    public Optional A00;
    public Optional A01;
    public static final FetchStickerPacksResult A03 = new FetchStickerPacksResult(null, null);
    public static final FetchStickerPacksResult A04 = new FetchStickerPacksResult(null, null);
    public static final FetchStickerPacksResult A02 = new FetchStickerPacksResult(null, null);
    public static final Parcelable.Creator CREATOR = new C51248OoS(21);

    public FetchStickerPacksResult(List list, Map map) {
        this.A01 = list != null ? Optional.m407of(ImmutableList.copyOf((Collection) list)) : Absent.INSTANCE;
        this.A00 = map != null ? Optional.m407of(ImmutableMap.copyOf(map)) : Absent.INSTANCE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final Optional A00(StickerPack stickerPack) {
        C24750yX.A0G(stickerPack, 0);
        Object obj = ((ImmutableMap) this.A00.get()).get(stickerPack.A0B);
        return obj != null ? new Present(obj) : Absent.INSTANCE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList((List) this.A01.orNull());
        parcel.writeMap((Map) this.A00.orNull());
    }
}
