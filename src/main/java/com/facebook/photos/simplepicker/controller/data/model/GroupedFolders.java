package com.facebook.photos.simplepicker.controller.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C83603uR;
import p000X.ECG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class GroupedFolders implements Parcelable {
    public static volatile ImmutableList A03;
    public static volatile ImmutableMap A04;
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(78);
    public ImmutableList A00;
    public ImmutableMap A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:23:0x0075 A[Catch: Exception -> 0x007f, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:3:0x0006, B:5:0x000e, B:9:0x0020, B:11:0x0028, B:13:0x0049, B:19:0x0069, B:23:0x0075, B:14:0x004e, B:16:0x0056, B:18:0x0065, B:20:0x006c), top: B:29:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            ImmutableList immutableListA01 = null;
            ImmutableMap immutableMap = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 == -683249211) {
                            str = "folders";
                            if (strA1q.equals("folders")) {
                                immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Folder.class);
                                C2N6.A07(immutableListA01, "folders");
                                if (!hashSetA0x.contains("folders")) {
                                    hashSetA0x = C18N.A0y(hashSetA0x);
                                    hashSetA0x.add(str);
                                }
                            }
                        } else if (iA03 == 2124757476 && strA1q.equals("grouped_folders")) {
                            immutableMap = (ImmutableMap) AbstractC39481nm.A02(abstractC78133k5, c4mv, C83603uR.A03(C38151ky.A03(String.class), C38151ky.A03(GroupedFoldersFieldList.class)));
                            str = "groupedFolders";
                            C2N6.A07(immutableMap, "groupedFolders");
                            if (!hashSetA0x.contains("groupedFolders")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add(str);
                            }
                        } else {
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GroupedFolders.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new GroupedFolders(immutableListA01, immutableMap, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GroupedFolders groupedFolders = (GroupedFolders) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "folders", groupedFolders.A00());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, groupedFolders.A01(), "grouped_folders");
            c4mk.A0j();
        }
    }

    public GroupedFolders(ImmutableList immutableList, ImmutableMap immutableMap, Set set) {
        this.A00 = immutableList;
        this.A01 = immutableMap;
        this.A02 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public ImmutableList A00() {
        if (this.A02.contains("folders")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = C1C4.A01(ImmutableList.builder());
                }
            }
        }
        return A03;
    }

    public ImmutableMap A01() {
        if (this.A02.contains("groupedFolders")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = AbstractC93744aC.A0R(C18O.A0O());
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GroupedFolders) {
                GroupedFolders groupedFolders = (GroupedFolders) obj;
                if (!C24750yX.areEqual(A00(), groupedFolders.A00()) || !C24750yX.areEqual(A01(), groupedFolders.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A03(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((Folder) c4ggA16.next(), i);
            }
        }
        ImmutableMap immutableMap = this.A01;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeParcelable((Parcelable) ECL.A0B(parcel, c4ggA0Y), i);
            }
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
