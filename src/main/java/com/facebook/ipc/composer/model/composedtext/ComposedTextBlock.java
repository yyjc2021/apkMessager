package com.facebook.ipc.composer.model.composedtext;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC39987IyC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class ComposedTextBlock implements Parcelable {
    public static volatile EnumC39987IyC A06;
    public static final Parcelable.Creator CREATOR = new C54143QqF(49);
    public int A00;
    public EnumC39987IyC A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0023 A[Catch: Exception -> 0x00b6, TryCatch #0 {Exception -> 0x00b6, blocks: (B:38:0x0010, B:40:0x0018, B:41:0x0020, B:42:0x0023, B:46:0x002f, B:48:0x0037, B:49:0x0049, B:51:0x0051, B:52:0x0056, B:54:0x005e, B:55:0x0066, B:57:0x006e, B:58:0x007a, B:60:0x0082, B:43:0x0026), top: B:66:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC39987IyC enumC39987IyC = null;
            int iA1y = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1011191118:
                                if (!strA1q.equals("entity_ranges")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposedEntityRange.class);
                                    C2N6.A07(immutableListM410of, "entityRanges");
                                    break;
                                }
                            case -288113398:
                                if (strA1q.equals("inline_style_ranges")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InlineStyleRange.class);
                                    C2N6.A07(immutableListM410of2, "inlineStyleRanges");
                                    break;
                                }
                                break;
                            case 3556653:
                                if (strA1q.equals("text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "text");
                                    break;
                                }
                                break;
                            case 95472323:
                                if (strA1q.equals("depth")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1286558636:
                                if (strA1q.equals("block_type")) {
                                    enumC39987IyC = (EnumC39987IyC) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC39987IyC.class);
                                    C2N6.A07(enumC39987IyC, "blockType");
                                    hashSetA0x = AbstractC22362AkN.A13("blockType", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposedTextBlock.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposedTextBlock composedTextBlock = new ComposedTextBlock();
            composedTextBlock.A01 = enumC39987IyC;
            composedTextBlock.A00 = iA1y;
            C2N6.A07(immutableListM410of, "entityRanges");
            composedTextBlock.A02 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "inlineStyleRanges");
            composedTextBlock.A03 = immutableListM410of2;
            C2N6.A07(strA04, "text");
            composedTextBlock.A04 = strA04;
            composedTextBlock.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composedTextBlock;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposedTextBlock composedTextBlock = (ComposedTextBlock) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composedTextBlock.A00(), "block_type");
            int i = composedTextBlock.A00;
            c4mk.A16("depth");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "entity_ranges", composedTextBlock.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inline_style_ranges", composedTextBlock.A03);
            AbstractC39481nm.A0E(c4mk, "text", composedTextBlock.A04);
            c4mk.A0j();
        }
    }

    public EnumC39987IyC A00() {
        if (this.A05.contains("blockType")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = EnumC39987IyC.UNSTYLED;
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposedTextBlock) {
                ComposedTextBlock composedTextBlock = (ComposedTextBlock) obj;
                if (A00() != composedTextBlock.A00() || this.A00 != composedTextBlock.A00 || !C24750yX.areEqual(this.A02, composedTextBlock.A02) || !C24750yX.areEqual(this.A03, composedTextBlock.A03) || !C24750yX.areEqual(this.A04, composedTextBlock.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, ((AbstractC165647oU.A08(A00()) + 31) * 31) + this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A01));
        parcel.writeInt(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposedEntityRange) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InlineStyleRange) c4ggA0a2.next(), i);
        }
        parcel.writeString(this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
