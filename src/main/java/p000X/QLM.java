package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.ipc.composer.model.ComposerTextData;
import com.facebook.ipc.composer.model.composedtext.ComposedEntityRange;
import com.facebook.ipc.composer.model.composedtext.ComposedTextBlock;
import com.facebook.ipc.composer.model.composedtext.InlineStyleRange;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class QLM {
    public final C58472je A00(ComposerTextData composerTextData) {
        String str;
        ImmutableList immutableList = composerTextData.A00;
        C24750yX.A0C(immutableList);
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            ComposedTextBlock composedTextBlock = (ComposedTextBlock) it.next();
            C24750yX.A0F(composedTextBlock);
            ImmutableList immutableList2 = composedTextBlock.A02;
            C24750yX.A0C(immutableList2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                ComposedEntityRange composedEntityRange = (ComposedEntityRange) it2.next();
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(25);
                GraphQLEntity graphQLEntity = composedEntityRange.A03;
                if (graphQLEntity != null) {
                    c58472jeA0H.A0A("id", graphQLEntity.A0S());
                    PgL pgL = composedEntityRange.A02;
                    if (pgL != null) {
                        c58472jeA0H.A0A("type", pgL.name());
                        String str2 = composedEntityRange.A04;
                        if (str2 != null && (str = composedEntityRange.A05) != null) {
                            C06T c06tA02 = GraphQlCallInput.A02.A02();
                            C06T.A00(c06tA02, str, "data");
                            C06T.A00(c06tA02, str2, "key");
                            AbstractC22354AkF.A1B(c06tA02, c58472jeA0H, "data");
                        }
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        Integer numValueOf = Integer.valueOf(composedEntityRange.A00);
                        C06T c06tA022 = anonymousClass067.A02();
                        C06T.A00(c06tA022, numValueOf, "length");
                        C06T.A00(c06tA022, Integer.valueOf(composedEntityRange.A01), "offset");
                        AbstractC22354AkF.A1B(c06tA022, c58472jeA0H, "range");
                        arrayListA0t.add(c58472jeA0H);
                    }
                }
            }
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(13);
            c58472jeA0H2.A09("depth", Integer.valueOf(composedTextBlock.A00));
            c58472jeA0H2.A0A("text", composedTextBlock.A04);
            c58472jeA0H2.A0A("type", composedTextBlock.A00().name());
            c58472jeA0H2.A0B("entities_with_ranges", arrayListA0t);
            ImmutableList immutableList3 = composedTextBlock.A03;
            C24750yX.A0C(immutableList3);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableList3);
            Iterator<E> it3 = immutableList3.iterator();
            while (it3.hasNext()) {
                InlineStyleRange inlineStyleRange = (InlineStyleRange) it3.next();
                C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(37);
                c58472jeA0H3.A0A("style", inlineStyleRange.A00().name());
                c58472jeA0H3.A09("length", Integer.valueOf(inlineStyleRange.A00));
                c58472jeA0H3.A09("offset", Integer.valueOf(inlineStyleRange.A01));
                arrayListA1S2.add(c58472jeA0H3);
            }
            c58472jeA0H2.A0B(AbstractC36434HSp.A00(47), arrayListA1S2);
            arrayListA1S.add(c58472jeA0H2);
        }
        C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(14);
        c58472jeA0H4.A0B("blocks", arrayListA1S);
        return c58472jeA0H4;
    }
}
