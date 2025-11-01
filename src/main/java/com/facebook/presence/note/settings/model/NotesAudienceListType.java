package com.facebook.presence.note.settings.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C44839L7x;

/* loaded from: classes6.dex */
public final class NotesAudienceListType extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ NotesAudienceListType[] A01;
    public static final NotesAudienceListType A02;
    public static final NotesAudienceListType A03;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        NotesAudienceListType notesAudienceListType = new NotesAudienceListType("ALLOWLIST", 0, 1);
        A02 = notesAudienceListType;
        NotesAudienceListType notesAudienceListType2 = new NotesAudienceListType("BLOCKLIST", 1, 2);
        A03 = notesAudienceListType2;
        NotesAudienceListType[] notesAudienceListTypeArr = {notesAudienceListType, notesAudienceListType2};
        A01 = notesAudienceListTypeArr;
        A00 = AbstractC269016z.A00(notesAudienceListTypeArr);
        CREATOR = new C44839L7x(11);
    }

    public NotesAudienceListType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static NotesAudienceListType valueOf(String str) {
        return (NotesAudienceListType) Enum.valueOf(NotesAudienceListType.class, str);
    }

    public static NotesAudienceListType[] values() {
        return (NotesAudienceListType[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0z(parcel, this);
    }
}
