package p000X;

import android.database.Cursor;
import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.Name;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class HG7 implements Iterator, Closeable {
    public Object A00;
    public boolean A01;
    public final Cursor A02;

    public HG7(Cursor cursor) {
        Preconditions.checkNotNull(cursor);
        this.A02 = cursor;
        this.A00 = null;
        this.A01 = true;
    }

    public Object A00(Cursor cursor) throws Exception {
        Integer num;
        String str;
        ImmutableList immutableListM410of;
        if (this instanceof EWT) {
            return Ft1.A0A.A01(cursor);
        }
        if (this instanceof EWV) {
            EWV ewv = (EWV) this;
            C56772gW c56772gW = new C56772gW();
            Cursor cursor2 = ((HG7) ewv).A02;
            long j = cursor2.getLong(ewv.A0G);
            c56772gW.A0T = j;
            long j2 = cursor2.getLong(ewv.A0U);
            if (j2 != 0) {
                j = j2;
            }
            c56772gW.A0S = j;
            String string = cursor2.getString(ewv.A01);
            c56772gW.A05(string != null ? GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(58), string) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
            String string2 = cursor2.getString(ewv.A0j);
            c56772gW.A06(string2 != null ? GraphQLStringDefUtil.A00().AVe("GraphQLMessengerThreadViewMode", string2) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
            String string3 = cursor2.getString(ewv.A0N);
            Uri uriA04 = null;
            if (!AbstractC29281Ij.A0A(string3)) {
                try {
                    uriA04 = C0C4.A04(string3);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            c56772gW.A0W = uriA04;
            String string4 = cursor2.getString(ewv.A0c);
            Uri uriA042 = null;
            if (!AbstractC29281Ij.A0A(string4)) {
                try {
                    uriA042 = C0C4.A04(string4);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
            }
            c56772gW.A0Z = uriA042;
            String string5 = cursor2.getString(ewv.A0O);
            Uri uriA043 = null;
            if (!AbstractC29281Ij.A0A(string5)) {
                try {
                    uriA043 = C0C4.A04(string5);
                } catch (SecurityException | UnsupportedOperationException unused3) {
                }
            }
            c56772gW.A0X = uriA043;
            GDs gDs = ewv.A0l;
            ImmutableList immutableListA01 = gDs.A01(cursor2.getString(ewv.A0W));
            ImmutableList immutableListA012 = gDs.A01(cursor2.getString(ewv.A0X));
            ImmutableList immutableListA013 = gDs.A01(cursor2.getString(ewv.A0Y));
            ImmutableList immutableListA014 = gDs.A01(cursor2.getString(ewv.A0b));
            ImmutableList immutableListA015 = gDs.A01(cursor2.getString(ewv.A0Z));
            int size = immutableListA01.size();
            if (immutableListA012.size() == size && immutableListA013.size() == size && immutableListA014.size() == size && immutableListA015.size() == size) {
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i = 0; i < size; i++) {
                    String strA0w = C18N.A0w(immutableListA01, i);
                    String strA0w2 = C18N.A0w(immutableListA012, i);
                    String strA0w3 = C18N.A0w(immutableListA013, i);
                    String strA0w4 = C18N.A0w(immutableListA014, i);
                    String strA0w5 = C18N.A0w(immutableListA015, i);
                    ECF.A1W(strA0w);
                    C2N6.A07(strA0w2, "reactionEmoji");
                    Uri uriA044 = null;
                    if (!AbstractC29281Ij.A0A(strA0w3)) {
                        try {
                            uriA044 = C0C4.A04(strA0w3);
                        } catch (SecurityException | UnsupportedOperationException unused4) {
                        }
                    }
                    Uri uriA045 = null;
                    if (!AbstractC29281Ij.A0A(strA0w4)) {
                        try {
                            uriA045 = C0C4.A04(strA0w4);
                        } catch (SecurityException | UnsupportedOperationException unused5) {
                        }
                    }
                    Uri uriA046 = null;
                    if (!AbstractC29281Ij.A0A(strA0w5)) {
                        try {
                            uriA046 = C0C4.A04(strA0w5);
                        } catch (SecurityException | UnsupportedOperationException unused6) {
                        }
                    }
                    builder.add((Object) new ThreadThemeReactionAssetInfo(uriA044, uriA046, uriA045, strA0w, strA0w2));
                }
                ImmutableList immutableListBuild = builder.build();
                c56772gW.A0e = immutableListBuild;
                C2N6.A07(immutableListBuild, "reactionAssets");
            }
            c56772gW.A01(gDs.A00(cursor.getString(ewv.A02)));
            c56772gW.A0O = cursor2.getInt(ewv.A0f);
            c56772gW.A0N = cursor2.getInt(ewv.A0e);
            c56772gW.A0P = cursor2.getInt(ewv.A0g);
            c56772gW.A00 = cursor2.getInt(ewv.A03);
            c56772gW.A04(gDs.A00(cursor.getString(ewv.A0J)));
            c56772gW.A0A = cursor2.getInt(ewv.A0H);
            c56772gW.A0B = cursor2.getInt(ewv.A0I);
            c56772gW.A0C = cursor2.getInt(ewv.A0K);
            c56772gW.A0D = cursor2.getInt(ewv.A0L);
            c56772gW.A0E = cursor2.getInt(ewv.A0M);
            c56772gW.A0F = cursor2.getInt(ewv.A0P);
            c56772gW.A0G = cursor2.getInt(ewv.A0Q);
            c56772gW.A0H = cursor2.getInt(ewv.A0R);
            c56772gW.A0I = cursor2.getInt(ewv.A0S);
            c56772gW.A0J = cursor2.getInt(ewv.A0T);
            c56772gW.A08 = cursor2.getInt(ewv.A0B);
            c56772gW.A02(gDs.A00(cursor.getString(ewv.A0D)));
            String string6 = cursor.getString(ewv.A00);
            if (string6 == null) {
                string6 = "";
            }
            c56772gW.A0f = string6;
            if (string6 == null) {
                C2N6.A07(string6, "accessibilityLabel");
                throw C0RU.createAndThrow();
            }
            c56772gW.A0Q = cursor2.getInt(ewv.A0h);
            c56772gW.A01 = cursor2.getInt(ewv.A04);
            c56772gW.A04 = cursor2.getInt(ewv.A07);
            c56772gW.A02 = cursor2.getInt(ewv.A05);
            c56772gW.A03 = cursor2.getInt(ewv.A06);
            c56772gW.A05 = cursor2.getInt(ewv.A08);
            c56772gW.A06 = cursor2.getInt(ewv.A09);
            c56772gW.A07 = cursor2.getInt(ewv.A0A);
            c56772gW.A0M = cursor2.getInt(ewv.A0d);
            c56772gW.A09 = cursor2.getInt(ewv.A0F);
            c56772gW.A0K = cursor2.getInt(ewv.A0V);
            c56772gW.A0R = cursor2.getInt(ewv.A0k);
            c56772gW.A0L = cursor2.getInt(ewv.A0a);
            c56772gW.A0l = cursor2.getString(ewv.A0i);
            String string7 = cursor2.getString(ewv.A0E);
            if (AbstractC29281Ij.A0A(string7)) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                try {
                    immutableListM410of = (ImmutableList) gDs.A00.A0N(new FGX(gDs), string7);
                    if (immutableListM410of == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                } catch (IOException e) {
                    C18N.A0I(gDs.A01).softReport("DbThreadThemeSerialization", AbstractC10760Rg.A0Z("Failed to deserialize int list: ", string7), e);
                    immutableListM410of = ImmutableList.m410of();
                }
            }
            c56772gW.A03(immutableListM410of);
            c56772gW.A0i = cursor2.getString(ewv.A0C);
            return new ThreadThemeInfo(c56772gW);
        }
        if (!(this instanceof EWU)) {
            if (this instanceof EWW) {
                return ECG.A0T(cursor.getString(((EWW) this).A00));
            }
            EWX ewx = (EWX) this;
            UserKey userKeyA02 = UserKey.A02(AbstractC93744aC.A0m(cursor, "user_key"));
            Name name = new Name(AbstractC93744aC.A0m(cursor, "first_name"), AbstractC93744aC.A0m(cursor, "last_name"), AbstractC93744aC.A0m(cursor, "name"));
            String strA0m = AbstractC93744aC.A0m(cursor, C18M.A00(546));
            PicSquare picSquareA01 = strA0m != null ? C101004nd.A01(ewx.A00.A01(strA0m)) : null;
            C1CS c1csA00 = C2LF.A00(Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("restriction_type"))));
            String strA0m2 = AbstractC93744aC.A0m(cursor, "messaging_actor_type");
            C1CR c1crValueOf = strA0m2 == null ? C1CR.A0D : C1CR.valueOf(strA0m2);
            int i2 = cursor.getInt(cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1073)));
            long jA02 = ECH.A02(cursor, AbstractC93724aA.A00(1074));
            boolean zA1N = AnonymousClass001.A1N(cursor.getInt(cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(374))));
            String strA0m3 = AbstractC93744aC.A0m(cursor, "username");
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A01(userKeyA02.type, userKeyA02.f3830id);
            c1cpA0g.A0S = name;
            c1cpA0g.A0h = picSquareA01;
            c1cpA0g.A0g = null;
            c1cpA0g.A0j = c1csA00;
            c1cpA0g.A00(c1crValueOf);
            c1cpA0g.A0E = i2;
            c1cpA0g.A0F = jA02;
            c1cpA0g.A26 = zA1N;
            c1cpA0g.A1O = strA0m3;
            return ECF.A11(c1cpA0g);
        }
        EWU ewu = (EWU) this;
        Cursor cursor3 = ((HG7) ewu).A02;
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(cursor3.getString(ewu.A0I), true);
        UserKey userKeyA022 = UserKey.A02(cursor3.getString(ewu.A0K));
        String string8 = cursor3.getString(ewu.A0J);
        Integer[] numArrA1b = AbstractC22354AkF.A1b();
        int length = numArrA1b.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                num = null;
                break;
            }
            num = numArrA1b[i3];
            if (Objects.equal(AbstractC33081Fjd.A00(num), string8)) {
                break;
            }
            i3++;
        }
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            Preconditions.checkNotNull(threadKeyA0Q);
            long j3 = cursor3.getLong(ewu.A0F);
            UserKey userKeyA023 = UserKey.A02(cursor3.getString(ewu.A04));
            int i4 = ewu.A0E;
            Integer numValueOf = cursor3.isNull(i4) ? null : Integer.valueOf(cursor3.getInt(i4));
            C32793Fbz c32793Fbz = new C32793Fbz();
            c32793Fbz.A01 = threadKeyA0Q;
            c32793Fbz.A04 = userKeyA022;
            c32793Fbz.A06 = num2;
            c32793Fbz.A02 = null;
            c32793Fbz.A00 = j3;
            c32793Fbz.A03 = userKeyA023;
            c32793Fbz.A05 = numValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32793Fbz;
        }
        String string9 = cursor3.getString(ewu.A0D);
        String string10 = cursor3.getString(ewu.A0H);
        boolean zA1N2 = AnonymousClass001.A1N(cursor3.getInt(ewu.A06));
        String string11 = cursor3.getString(ewu.A0C);
        C1CR c1crValueOf2 = string11 == null ? C1CR.A0D : C1CR.valueOf(string11);
        WorkUserForeignEntityInfo workUserForeignEntityInfoA00 = C101004nd.A00(cursor3.getString(ewu.A0M));
        int i5 = ewu.A0G;
        C1CS c1csA002 = cursor3.isNull(i5) ? C1CS.A05 : C2LF.A00(Integer.valueOf(cursor3.getInt(i5)));
        int i6 = cursor3.getInt(ewu.A02);
        int i7 = cursor3.getInt(ewu.A01);
        String string12 = cursor3.getString(ewu.A0L);
        try {
            C2MA c2ma = C2MA.NOT_BLOCKED;
            Preconditions.checkNotNull(userKeyA022);
            String strA00 = AbstractC76793hO.A00(99);
            if (userKeyA022 == null) {
                Preconditions.checkNotNull(userKeyA022, strA00);
                throw C0RU.createAndThrow();
            }
            ParticipantInfo participantInfo = new ParticipantInfo(c1crValueOf2, c2ma, userKeyA022, workUserForeignEntityInfoA00, c1csA002, string9, null, null, string10, null, string12, null, null, null, i6, i7, 0, -1L, 0L, 0L, 0L, 0L, zA1N2, false, false, false);
            int i8 = ewu.A04;
            UserKey userKeyA024 = cursor3.isNull(i8) ? null : UserKey.A02(cursor3.getString(i8));
            int i9 = ewu.A0E;
            int i10 = cursor3.isNull(i9) ? -1 : cursor3.getInt(i9);
            C2ME c2me = new C2ME();
            c2me.A05 = participantInfo;
            c2me.A01 = cursor3.getLong(ewu.A09);
            c2me.A02 = cursor3.getLong(ewu.A0A);
            c2me.A03 = cursor3.getLong(ewu.A0B);
            c2me.A0B = cursor3.getString(ewu.A08);
            c2me.A0F = AbstractC93754aD.A1T(cursor3.getInt(ewu.A05), 1);
            c2me.A02(AbstractC33156Fkt.A00(cursor3.getInt(ewu.A00)));
            c2me.A0I = AnonymousClass001.A1P(cursor3.getInt(ewu.A07), 1);
            c2me.A0E = cursor3.getInt(ewu.A03) == 1;
            c2me.A08 = userKeyA024;
            c2me.A00 = i10;
            Preconditions.checkNotNull(threadKeyA0Q);
            ThreadParticipant threadParticipant = new ThreadParticipant(c2me);
            Preconditions.checkNotNull(num);
            C32793Fbz c32793Fbz2 = new C32793Fbz();
            c32793Fbz2.A01 = threadKeyA0Q;
            c32793Fbz2.A02 = threadParticipant;
            c32793Fbz2.A06 = num;
            c32793Fbz2.A04 = null;
            c32793Fbz2.A00 = 0L;
            c32793Fbz2.A03 = null;
            c32793Fbz2.A05 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32793Fbz2;
        } catch (RuntimeException e2) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(e2.getMessage());
            sbA0k.append(AbstractC93724aA.A00(546));
            sbA0k.append(threadKeyA0Q);
            sbA0k.append(", type: ");
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        str = "BOT";
                        break;
                    case 2:
                        str = "REQUEST";
                        break;
                    default:
                        str = "PARTICIPANT";
                        break;
                }
            } else {
                str = StrictModeDI.empty;
            }
            sbA0k.append(str);
            throw AnonymousClass001.A0T(C18P.A0n(AbstractC76793hO.A00(48), string9, sbA0k));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A02.close();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.A01) {
            this.A01 = false;
            Cursor cursor = this.A02;
            this.A00 = cursor.moveToNext() ? A00(cursor) : null;
        }
        return this.A00 != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.A01) {
            this.A01 = false;
            Cursor cursor = this.A02;
            this.A00 = cursor.moveToNext() ? A00(cursor) : null;
        }
        this.A01 = true;
        return this.A00;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(getClass().toString(), " does not support remove()"));
    }
}
