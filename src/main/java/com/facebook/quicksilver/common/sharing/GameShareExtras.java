package com.facebook.quicksilver.common.sharing;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import java.io.IOException;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public abstract class GameShareExtras implements Parcelable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public GameShareExtras(Parcel parcel) {
        this.A01 = parcel.readString();
        this.A02 = parcel.readString();
        this.A03 = parcel.readString();
        this.A00 = parcel.readString();
        A01(parcel);
    }

    public Integer A00() {
        return this instanceof GameEntityShareExtras ? ((GameEntityShareExtras) this).A00 : ((GameAsyncShareExtras) this).A01;
    }

    public void A01(Parcel parcel) {
        if (this instanceof GameEntityShareExtras) {
            GameEntityShareExtras gameEntityShareExtras = (GameEntityShareExtras) this;
            gameEntityShareExtras.A03 = parcel.readString();
            gameEntityShareExtras.A02 = parcel.readString();
            gameEntityShareExtras.A01 = parcel.readString();
            return;
        }
        GameAsyncShareExtras gameAsyncShareExtras = (GameAsyncShareExtras) this;
        gameAsyncShareExtras.A06 = parcel.readString();
        gameAsyncShareExtras.A03 = parcel.readString();
        gameAsyncShareExtras.A04 = parcel.readString();
        gameAsyncShareExtras.A05 = parcel.readString();
        gameAsyncShareExtras.A02 = parcel.readString();
        int iDataPosition = parcel.dataPosition();
        String string = parcel.readString();
        if (string != null) {
            File fileA0G = AnonymousClass001.A0G(string);
            gameAsyncShareExtras.A00 = fileA0G;
            if (fileA0G.exists()) {
                return;
            }
            gameAsyncShareExtras.A00 = null;
            parcel.setDataPosition(iDataPosition);
        }
    }

    public void A02(Parcel parcel) {
        String str;
        if (this instanceof GameEntityShareExtras) {
            GameEntityShareExtras gameEntityShareExtras = (GameEntityShareExtras) this;
            parcel.writeString(gameEntityShareExtras.A03);
            parcel.writeString(gameEntityShareExtras.A02);
            str = gameEntityShareExtras.A01;
        } else {
            GameAsyncShareExtras gameAsyncShareExtras = (GameAsyncShareExtras) this;
            parcel.writeString(gameAsyncShareExtras.A06);
            parcel.writeString(gameAsyncShareExtras.A03);
            parcel.writeString(gameAsyncShareExtras.A04);
            parcel.writeString(gameAsyncShareExtras.A05);
            parcel.writeString(gameAsyncShareExtras.A02);
            File file = gameAsyncShareExtras.A00;
            str = null;
            if (file != null) {
                try {
                    parcel.writeString(file.getCanonicalPath());
                    return;
                } catch (IOException e) {
                    C18960nH.A0Q("GameAsyncShareExtras", e, "Failed to determine canonical path of media file");
                    parcel.writeString(null);
                    return;
                }
            }
        }
        parcel.writeString(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        A02(parcel);
    }
}
