package com.facebook.presence.note.settings.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C44839L7x;

/* loaded from: classes6.dex */
public final class NotesAudienceControlType extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ NotesAudienceControlType[] A01;
    public static final NotesAudienceControlType A02;
    public static final NotesAudienceControlType A03;
    public static final NotesAudienceControlType A04;
    public static final NotesAudienceControlType A05;
    public static final NotesAudienceControlType A06;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        NotesAudienceControlType notesAudienceControlType = new NotesAudienceControlType("FRIENDS", 0, 1);
        A04 = notesAudienceControlType;
        NotesAudienceControlType notesAudienceControlType2 = new NotesAudienceControlType("CONTACTS", 1, 2);
        A02 = notesAudienceControlType2;
        NotesAudienceControlType notesAudienceControlType3 = new NotesAudienceControlType("CUSTOM", 2, 3);
        A03 = notesAudienceControlType3;
        NotesAudienceControlType notesAudienceControlType4 = new NotesAudienceControlType("INTERNAL", 3, 4);
        A05 = notesAudienceControlType4;
        NotesAudienceControlType notesAudienceControlType5 = new NotesAudienceControlType("PUBLIC", 4, 5);
        A06 = notesAudienceControlType5;
        NotesAudienceControlType[] notesAudienceControlTypeArr = {notesAudienceControlType, notesAudienceControlType2, notesAudienceControlType3, notesAudienceControlType4, notesAudienceControlType5};
        A01 = notesAudienceControlTypeArr;
        A00 = AbstractC269016z.A00(notesAudienceControlTypeArr);
        CREATOR = new C44839L7x(10);
    }

    public NotesAudienceControlType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static NotesAudienceControlType valueOf(String str) {
        return (NotesAudienceControlType) Enum.valueOf(NotesAudienceControlType.class, str);
    }

    public static NotesAudienceControlType[] values() {
        return (NotesAudienceControlType[]) A01.clone();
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
