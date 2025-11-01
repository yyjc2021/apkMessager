package p000X;

import com.facebook.contacts.graphql.Contact;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FMx */
/* loaded from: classes7.dex */
public enum EnumC32504FMx {
    ME,
    FRIEND,
    USER_CONTACT,
    UNMATCHED,
    PAGE;

    public static final ImmutableList A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;
    public static final ImmutableList A03;
    public static final ImmutableList A04;
    public static final ImmutableList A05;
    public static final ImmutableList A06;
    public static final ImmutableList A07;

    static {
        EnumC32504FMx enumC32504FMx = ME;
        EnumC32504FMx enumC32504FMx2 = FRIEND;
        EnumC32504FMx enumC32504FMx3 = USER_CONTACT;
        EnumC32504FMx enumC32504FMx4 = PAGE;
        A02 = ImmutableList.m411of((Object) enumC32504FMx2);
        A03 = ImmutableList.m412of((Object) enumC32504FMx2, (Object) enumC32504FMx);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) enumC32504FMx2, (Object) enumC32504FMx4);
        A04 = immutableListM412of;
        A07 = ImmutableList.m413of((Object) enumC32504FMx, (Object) enumC32504FMx2, (Object) enumC32504FMx3);
        A01 = immutableListM412of;
        A05 = ImmutableList.m412of((Object) enumC32504FMx2, (Object) enumC32504FMx3);
        A06 = ImmutableList.m411of((Object) enumC32504FMx4);
        A00 = ImmutableList.copyOf(values());
    }

    public static EnumC32504FMx A00(Contact contact, String str) {
        Preconditions.checkNotNull(str);
        C3DF c3df = C3DF.$redex_init_class;
        int iOrdinal = contact.mContactProfileType.ordinal();
        return iOrdinal != 2 ? iOrdinal != 0 ? UNMATCHED : EnumC121675o9.ARE_FRIENDS.equals(contact.mFriendshipStatus) ? FRIEND : str.equals(contact.mProfileFbid) ? ME : USER_CONTACT : PAGE;
    }
}
