package p000X;

import android.content.Context;
import android.text.Editable;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.ipc.composer.model.composedtext.ComposedEntityRange;
import com.facebook.ipc.composer.model.composedtext.ComposedTextBlock;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKV {
    public Context A00;

    public static final void A00(Editable editable, ImmutableList.Builder builder, String str, int i, int i2) {
        int i3 = i2 + i;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(editable, 1);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        L6P[] l6pArr = (L6P[]) editable.getSpans(i, i3, L6P.class);
        Arrays.sort(l6pArr, new C36851HeM((Function2) new HTW(editable, 21), 1));
        if (0 < l6pArr.length) {
            C24750yX.A0A(l6pArr[0]);
            throw AnonymousClass001.A0R("isOptout");
        }
        arrayListA0v.addAll(arrayListA0t);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Object[] spans = editable.getSpans(i, i3, C37164Hji.class);
        C24750yX.A0C(spans);
        for (C37164Hji c37164Hji : (C37164Hji[]) spans) {
            if (!AbstractC18140lj.A0a(c37164Hji.A05(), "Hashtag")) {
                int iBF8 = c37164Hji.BF8(editable) - i;
                int iAm6 = c37164Hji.Am6(editable) - i;
                try {
                    SCP scpA00 = GraphQLEntity.A00(c37164Hji.A05());
                    scpA00.A1W(3355, String.valueOf(c37164Hji.A06.A01));
                    GraphQLEntity graphQLEntityA1v = scpA00.A1v();
                    PgL pgL = PgL.MENTION;
                    J72 j72A00 = AbstractC41008Jaf.A00(new C40924JYd(iBF8, iAm6 - iBF8), editable.toString());
                    arrayListA0t2.add(new ComposedEntityRange(pgL, graphQLEntityA1v, null, null, j72A00.A00, j72A00.A01));
                } catch (J08 e) {
                    C18960nH.A0J("ComposedBlocksConverter", e.getMessage(), e);
                }
            }
        }
        arrayListA0v.addAll(arrayListA0t2);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        ImmutableList.m410of();
        EnumC39987IyC enumC39987IyC = EnumC39987IyC.UNSTYLED;
        HashSet hashSetA0e = AbstractC93764aE.A0e("blockType", hashSetA0x, hashSetA0x);
        C2N6.A07(str, "text");
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
        C2N6.A07(immutableListCopyOf, "entityRanges");
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C2N6.A07(immutableListM410of, "inlineStyleRanges");
        ComposedTextBlock composedTextBlock = new ComposedTextBlock();
        composedTextBlock.A01 = enumC39987IyC;
        composedTextBlock.A00 = 0;
        C2N6.A07(immutableListCopyOf, "entityRanges");
        composedTextBlock.A02 = immutableListCopyOf;
        C2N6.A07(immutableListM410of, "inlineStyleRanges");
        composedTextBlock.A03 = immutableListM410of;
        C2N6.A07(str, "text");
        composedTextBlock.A04 = str;
        composedTextBlock.A05 = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) composedTextBlock);
    }
}
